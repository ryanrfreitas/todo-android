package com.ryan.todo

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate

class Store(ctx: Context) {
    val prefs = ctx.getSharedPreferences("todo", Context.MODE_PRIVATE)

    val items = mutableStateListOf<Item>()
    var doneToday by mutableStateOf(0)
    var vault by mutableStateOf<String?>(prefs.getString("vault", null))
        private set
    var sync: Sync? = null

    init {
        val raw = prefs.getString("items", null)
        if (raw != null) {
            try {
                val arr = JSONArray(raw)
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    items.add(
                        Item(
                            id = o.getString("id"),
                            title = o.getString("title"),
                            due = if (o.isNull("due")) null else LocalDate.parse(o.getString("due")),
                            priority = if (o.isNull("priority")) null else o.getInt("priority"),
                        )
                    )
                }
            } catch (e: Exception) { }
        }
        checkDay()
    }

    private fun today() = LocalDate.now().toString()

    /** Zera o contador quando vira o dia. */
    fun checkDay() {
        doneToday = if (prefs.getString("doneDay", "") == today()) prefs.getInt("doneCount", 0) else 0
    }

    private fun persistDone(notifySync: Boolean) {
        prefs.edit().putString("doneDay", today()).putInt("doneCount", doneToday).apply()
        if (notifySync) sync?.kickStats()
    }

    private fun save(notifySync: Boolean = true) {
        val arr = JSONArray()
        for (it in items) {
            arr.put(JSONObject().apply {
                put("id", it.id)
                put("title", it.title)
                put("due", it.due?.toString() ?: JSONObject.NULL)
                put("priority", it.priority ?: JSONObject.NULL)
            })
        }
        prefs.edit().putString("items", arr.toString()).apply()
        if (notifySync) sync?.kick()
    }

    fun setVault(code: String) {
        prefs.edit().putString("vault", code).remove("sync_known").remove("sync_items").remove("sync_stats").apply()
        vault = code
        sync?.kick()
    }

    /** Por prioridade, depois por data, depois pela ordem em que entraram. */
    fun sorted(): List<Item> =
        items.withIndex()
            .sortedWith(compareBy({ it.value.priority ?: 4 }, { it.value.due ?: LocalDate.MAX }, { it.index }))
            .map { it.value }

    fun add(parsed: Parsed) {
        items.add(0, Item(title = parsed.title, due = parsed.due, priority = parsed.priority))
        save()
    }

    fun update(item: Item) {
        val i = items.indexOfFirst { it.id == item.id }
        if (i >= 0 && items[i] != item) {
            items[i] = item
            save()
        }
    }

    fun remove(item: Item) {
        items.removeAll { it.id == item.id }
        save()
    }

    fun complete(item: Item) {
        checkDay()
        doneToday += 1
        persistDone(true)
        items.removeAll { it.id == item.id }
        save()
    }

    // Mudanças vindas do Mac: não voltam para a nuvem.
    fun applyRemote(list: List<Item>) {
        items.clear()
        items.addAll(list)
        save(notifySync = false)
    }

    fun applyRemoteDone(n: Int) {
        if (n == doneToday) return
        doneToday = n
        persistDone(false)
    }
}
