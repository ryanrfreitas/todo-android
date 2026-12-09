package com.ryan.todo

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.time.LocalDate

private const val BASE = "https://kquzhefvyehmpejqglee.supabase.co/rest/v1"
private const val KEY = "sb_publishable_gy6Nwcab6ODkxZT51Q5VAA_hlX9TlKi"
private const val EPOCH = "1970-01-01T00:00:00+00:00"

data class SyncRow(
    val id: String,
    val title: String,
    val done: Boolean,
    val due: String?,
    val priority: Int?,
    val deleted: Boolean,
) {
    var updatedAt: String? = null

    fun toJson(vault: String): JSONObject = JSONObject().apply {
        put("id", id)
        put("vault", vault)
        put("title", title)
        put("done", done)
        put("due", due ?: JSONObject.NULL)
        put("priority", priority ?: JSONObject.NULL)
        put("deleted", deleted)
    }

    companion object {
        fun fromJson(o: JSONObject): SyncRow = SyncRow(
            id = o.getString("id"),
            title = o.optString("title", ""),
            done = o.optBoolean("done", false),
            due = if (o.isNull("due")) null else o.getString("due"),
            priority = if (o.isNull("priority")) null else o.getInt("priority"),
            deleted = o.optBoolean("deleted", false),
        ).also { it.updatedAt = o.optString("updated_at", null) }
    }
}

/** Envia as mudanças para a nuvem e busca as feitas no outro aparelho. */
class Sync(private val store: Store, private val scope: CoroutineScope) {
    private val trigger = Channel<Unit>(Channel.CONFLATED)
    @Volatile private var dirtyStats = false
    private val known = HashMap<String, SyncRow>()
    private var sinceItems = EPOCH
    private var sinceStats = EPOCH
    private var loadedFor: String? = null

    fun kick() { trigger.trySend(Unit) }
    fun kickStats() { dirtyStats = true; kick() }

    fun start() {
        scope.launch(Dispatchers.IO) {
            while (isActive) {
                withTimeoutOrNull(6000) {
                    trigger.receive()
                    delay(700)
                }
                try { tick() } catch (e: Exception) { }
            }
        }
    }

    private fun loadState(vault: String) {
        if (loadedFor == vault) return
        loadedFor = vault
        known.clear()
        sinceItems = store.prefs.getString("sync_items", EPOCH) ?: EPOCH
        sinceStats = store.prefs.getString("sync_stats", EPOCH) ?: EPOCH
        val raw = store.prefs.getString("sync_known", null)
        if (raw != null) {
            try {
                val arr = JSONArray(raw)
                for (i in 0 until arr.length()) {
                    val r = SyncRow.fromJson(arr.getJSONObject(i))
                    known[r.id] = r
                }
            } catch (e: Exception) { }
        }
    }

    private fun saveState(vault: String) {
        val arr = JSONArray()
        for (r in known.values) arr.put(r.toJson(vault))
        store.prefs.edit()
            .putString("sync_known", arr.toString())
            .putString("sync_items", sinceItems)
            .putString("sync_stats", sinceStats)
            .apply()
    }

    private fun http(vault: String, method: String, path: String, body: String? = null, prefer: String? = null): Pair<Int, String> {
        val c = URL(BASE + path).openConnection() as HttpURLConnection
        try {
            c.requestMethod = method
            c.connectTimeout = 15000
            c.readTimeout = 15000
            c.setRequestProperty("apikey", KEY)
            c.setRequestProperty("x-vault", vault)
            c.setRequestProperty("Content-Type", "application/json")
            if (prefer != null) c.setRequestProperty("Prefer", prefer)
            if (body != null) {
                c.doOutput = true
                c.outputStream.use { it.write(body.toByteArray(Charsets.UTF_8)) }
            }
            val code = c.responseCode
            val stream = if (code in 200..299) c.inputStream else c.errorStream
            val text = stream?.bufferedReader()?.use { it.readText() } ?: ""
            return code to text
        } finally {
            c.disconnect()
        }
    }

    private fun enc(s: String) = s.replace("+", "%2B")

    private suspend fun tick() {
        val vault = store.vault ?: return
        loadState(vault)

        // 1) envia o que mudou aqui
        val snap = withContext(Dispatchers.Main) { store.items.toList() }
        val rows = ArrayList<SyncRow>()
        val current = HashMap<String, SyncRow>()
        for (item in snap) {
            val r = SyncRow(item.id, item.title, false, item.due?.toString(), item.priority, false)
            current[r.id] = r
            if (known[r.id] != r) rows.add(r)
        }
        for ((id, k) in known) {
            if (current[id] == null) rows.add(k.copy(deleted = true))
        }
        if (rows.isNotEmpty()) {
            val arr = JSONArray()
            for (r in rows) arr.put(r.toJson(vault))
            val (code, _) = http(vault, "POST", "/todo_items?on_conflict=id", arr.toString(),
                "resolution=merge-duplicates,return=minimal")
            if (code in 200..299) {
                for (r in rows) if (r.deleted) known.remove(r.id) else known[r.id] = r
                saveState(vault)
            }
        }

        // 2) envia a contagem do dia
        if (dirtyStats) {
            val n = withContext(Dispatchers.Main) { store.doneToday }
            val body = JSONArray().put(JSONObject().apply {
                put("vault", vault); put("day", LocalDate.now().toString()); put("done_count", n)
            })
            val (code, _) = http(vault, "POST", "/todo_stats?on_conflict=vault,day", body.toString(),
                "resolution=merge-duplicates,return=minimal")
            if (code in 200..299) dirtyStats = false
        }

        // 3) busca o que mudou no outro aparelho
        val (ci, ti) = http(vault, "GET", "/todo_items?select=*&updated_at=gt." + enc(sinceItems) + "&order=updated_at.asc&limit=500")
        if (ci in 200..299) {
            val arr = JSONArray(ti)
            if (arr.length() > 0) {
                val remote = (0 until arr.length()).map { SyncRow.fromJson(arr.getJSONObject(it)) }
                val list = withContext(Dispatchers.Main) { store.items.toMutableList() }
                var changed = false
                for (r in remote) {
                    val idx = list.indexOfFirst { it.id == r.id }
                    if (r.deleted) {
                        known.remove(r.id)
                        if (idx >= 0) { list.removeAt(idx); changed = true }
                        continue
                    }
                    known[r.id] = r
                    val fresh = Item(r.id, r.title, r.due?.let { d -> LocalDate.parse(d) }, r.priority)
                    if (idx >= 0) {
                        if (list[idx] != fresh) { list[idx] = fresh; changed = true }
                    } else {
                        list.add(0, fresh)
                        changed = true
                    }
                }
                if (changed) withContext(Dispatchers.Main) { store.applyRemote(list) }
                remote.last().updatedAt?.let { sinceItems = it }
                saveState(vault)
            }
        }

        val (cs, ts) = http(vault, "GET", "/todo_stats?select=*&updated_at=gt." + enc(sinceStats) + "&order=updated_at.asc&limit=50")
        if (cs in 200..299) {
            val arr = JSONArray(ts)
            if (arr.length() > 0) {
                val today = LocalDate.now().toString()
                var latest: String? = null
                var count: Int? = null
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    latest = o.optString("updated_at", null) ?: latest
                    if (o.getString("day") == today) count = o.getInt("done_count")
                }
                if (!dirtyStats && count != null) withContext(Dispatchers.Main) { store.applyRemoteDone(count) }
                if (latest != null) sinceStats = latest
                saveState(vault)
            }
        }
    }
}
