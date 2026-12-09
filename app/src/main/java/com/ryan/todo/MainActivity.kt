package com.ryan.todo

import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import kotlin.random.Random

// Identidade (Style guide Ryan Freitas v1.0)
object Brand {
    val black = Color(0xFF000000)
    val card = Color(0xFF121212)
    val border = Color(0xFF262626)
    val accent = Color(0xFFE8FF00)
    val button = Color(0xFFF1FA00)
    val gray = Color(0xFF8C8C8C)
    val ink = Color(0xFF0A0A0A)
}

private val font: FontFamily = FontFamily.Default

private fun ts(size: Int, weight: FontWeight = FontWeight.Normal, color: Color = Color.White, spacing: Float = 0f) =
    TextStyle(fontFamily = font, fontSize = size.sp, fontWeight = weight, color = color, letterSpacing = spacing.sp)

class MainActivity : ComponentActivity() {
    private lateinit var store: Store
    private lateinit var sync: Sync

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        store = Store(applicationContext)
        sync = Sync(store, CoroutineScope(SupervisorJob() + Dispatchers.IO))
        store.sync = sync
        sync.start()
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Brand.accent, onPrimary = Brand.ink,
                surface = Brand.card, onSurface = Color.White,
                background = Brand.black, onBackground = Color.White,
                surfaceVariant = Brand.border, onSurfaceVariant = Brand.gray,
            )) {
                Box(Modifier.fillMaxSize().background(Brand.black)) {
                    if (store.vault == null) PairScreen(store) else TodoScreen(store)
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if (::store.isInitialized) { store.checkDay(); sync.kick() }
    }
}

@Composable
fun RMark(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val s = minOf(size.width / 350f, size.height / 340f)
        val p = Path()
        p.moveTo(0f, 0f)
        p.lineTo(170f * s, 0f)
        p.lineTo(170f * s, 340f * s)
        p.arcTo(Rect(Offset(0f, 0f), Size(340f * s, 340f * s)), 90f, 90f, false)
        p.close()
        p.moveTo(350f * s, 0f)
        p.lineTo(350f * s, 170f * s)
        p.lineTo(180f * s, 170f * s)
        p.close()
        drawPath(p, Brand.accent)
    }
}

@Composable
fun PairScreen(store: Store) {
    val ctx = LocalContext.current
    var code by remember { mutableStateOf("") }
    val ok = code.trim().length >= 16
    Column(Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 40.dp)) {
        RMark(Modifier.size(22.dp))
        Spacer(Modifier.height(26.dp))
        Text(
            buildAnnotatedString {
                withStyle(SpanStyle(color = Color.White)) { append("Olá Ryan,") }
                withStyle(SpanStyle(color = Brand.gray)) { append(" vamos ligar\no celular ao seu Mac.") }
            },
            style = ts(28, FontWeight.Medium, spacing = -1.5f).copy(lineHeight = 31.sp),
        )
        Spacer(Modifier.height(18.dp))
        Text(
            noWidow("No Mac, abra o app To-do e use o menu To-do, Copiar código de sincronização. Depois cole o código aqui."),
            style = ts(15, spacing = -0.2f, color = Brand.accent).copy(lineHeight = 22.sp),
        )
        Spacer(Modifier.height(28.dp))
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(26.dp)).background(Brand.card)
                .border(1.dp, Brand.border, RoundedCornerShape(26.dp))
                .padding(start = 16.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.weight(1f)) {
                if (code.isEmpty()) Text("código de sincronização", style = ts(15, color = Brand.gray))
                BasicTextField(
                    value = code,
                    onValueChange = { code = it.trim() },
                    singleLine = true,
                    textStyle = ts(15),
                    cursorBrush = SolidColor(Brand.accent),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { if (ok) store.setVault(code.trim()) }),
                )
            }
            Box(
                Modifier.height(28.dp).clip(RoundedCornerShape(14.dp))
                    .background(if (ok) Brand.button else Brand.border)
                    .clickable(enabled = ok) { store.setVault(code.trim()) }
                    .padding(horizontal = 14.dp),
                contentAlignment = Alignment.Center,
            ) { Text("Conectar", style = ts(13, FontWeight.Medium, if (ok) Brand.ink else Brand.gray)) }
        }
        Spacer(Modifier.height(14.dp))
        Text(
            "Colar o que está copiado",
            style = ts(13, color = Brand.gray, spacing = -0.2f),
            modifier = Modifier.clickable {
                val cm = ctx.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val t = cm.primaryClip?.getItemAt(0)?.text?.toString()?.trim()
                if (!t.isNullOrEmpty()) code = t
            }.padding(vertical = 6.dp),
        )
    }
}

@Composable
fun PriorityPill(level: Int) {
    val filled = level == 1
    val tint = if (level == 3) Brand.gray else Brand.accent
    Box(
        Modifier.clip(CircleShape)
            .background(if (filled) Brand.accent else Color.Transparent)
            .border(BorderStroke(1.dp, tint), CircleShape)
            .padding(horizontal = 9.dp, vertical = 3.dp),
    ) { Text("p$level", style = ts(12, FontWeight.Medium, if (filled) Brand.ink else tint, -0.2f)) }
}

@Composable
fun MenuDialog(onDismiss: () -> Unit, content: @Composable () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Column(
            Modifier.clip(RoundedCornerShape(18.dp)).background(Brand.card)
                .border(1.dp, Brand.border, RoundedCornerShape(18.dp)).padding(10.dp),
        ) { content() }
    }
}

@Composable
fun OptionRow(onClick: () -> Unit, content: @Composable () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) { content() }
}

@Composable
fun OptionText(label: String, onClick: () -> Unit) =
    OptionRow(onClick) { Text(label, style = ts(15)) }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoRow(
    item: Item,
    onComplete: () -> Unit,
    onDelete: () -> Unit,
    onChange: (Item) -> Unit,
    onNote: (String) -> Unit,
) {
    val scope = rememberCoroutineScope()
    var checked by remember(item.id) { mutableStateOf(false) }
    var showDate by remember { mutableStateOf(false) }
    var showPicker by remember { mutableStateOf(false) }
    var showPrio by remember { mutableStateOf(false) }
    var text by remember(item.id) { mutableStateOf(item.title) }
    LaunchedEffect(item.title) { if (item.title != text) text = item.title }
    val today = LocalDate.now()
    val late = item.due != null && item.due < today

    fun setDue(d: LocalDate?) {
        showDate = false
        onChange(item.copy(due = d))
        if (d != null) onNote(Phrases.fill(Phrases.rand(Phrases.dateChanged), data = dueLabel(d).lowercase()))
        else onNote(Phrases.rand(Phrases.dateCleared))
    }
    fun setPrio(p: Int?) {
        showPrio = false
        onChange(item.copy(priority = p))
        if (p != null) onNote(Phrases.fill(Phrases.rand(Phrases.prioChanged), p = "p$p"))
        else onNote(Phrases.rand(Phrases.prioCleared))
    }

    Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier.size(44.dp).clickable(
                indication = null,
                interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
            ) {
                if (!checked) {
                    checked = true
                    scope.launch { delay(450); onComplete() }
                }
            },
            contentAlignment = Alignment.Center,
        ) {
            Box(
                Modifier.size(20.dp).clip(CircleShape)
                    .background(if (checked) Brand.accent else Color.Transparent)
                    .border(1.5.dp, if (checked) Brand.accent else Brand.gray, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                if (checked) Canvas(Modifier.size(10.dp)) {
                    val w = 1.8.dp.toPx()
                    drawLine(Brand.ink, Offset(size.width * 0.1f, size.height * 0.55f), Offset(size.width * 0.4f, size.height * 0.85f), w, StrokeCap.Round)
                    drawLine(Brand.ink, Offset(size.width * 0.4f, size.height * 0.85f), Offset(size.width * 0.92f, size.height * 0.2f), w, StrokeCap.Round)
                }
            }
        }
        Spacer(Modifier.width(2.dp))
        Box(Modifier.weight(1f)) {
            BasicTextField(
                value = text,
                onValueChange = { text = it; onChange(item.copy(title = it)) },
                textStyle = ts(16, color = if (checked) Brand.gray else Color.White, spacing = -0.3f)
                    .copy(textDecoration = if (checked) TextDecoration.LineThrough else TextDecoration.None),
                cursorBrush = SolidColor(Brand.accent),
            )
        }
        Spacer(Modifier.width(8.dp))
        Text(
            item.due?.let { dueLabel(it) } ?: "+ data",
            style = ts(12, FontWeight.Medium, if (late) Brand.accent else Brand.gray, -0.2f),
            modifier = Modifier.clickable { showDate = true }.padding(horizontal = 4.dp, vertical = 10.dp),
        )
        Box(Modifier.clickable { showPrio = true }.padding(horizontal = 4.dp, vertical = 8.dp)) {
            if (item.priority != null) PriorityPill(item.priority)
            else Text("+ p", style = ts(12, FontWeight.Medium, Brand.gray, -0.2f), modifier = Modifier.padding(vertical = 2.dp))
        }
        Box(Modifier.size(36.dp).clickable(onClick = onDelete), contentAlignment = Alignment.Center) {
            Canvas(Modifier.size(10.dp)) {
                val w = 1.4.dp.toPx()
                drawLine(Brand.gray, Offset(0f, 0f), Offset(size.width, size.height), w, StrokeCap.Round)
                drawLine(Brand.gray, Offset(size.width, 0f), Offset(0f, size.height), w, StrokeCap.Round)
            }
        }
    }

    if (showDate) MenuDialog({ showDate = false }) {
        OptionText("Hoje") { setDue(today) }
        OptionText("Amanhã") { setDue(today.plusDays(1)) }
        OptionText("Semana que vem") { setDue(today.plusDays(7)) }
        OptionText("Escolher data...") { showDate = false; showPicker = true }
        if (item.due != null) OptionText("Sem data") { setDue(null) }
    }
    if (showPicker) {
        val state = rememberDatePickerState(
            initialSelectedDateMillis = (item.due ?: today).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
        )
        DatePickerDialog(
            onDismissRequest = { showPicker = false },
            confirmButton = {
                TextButton(onClick = {
                    val ms = state.selectedDateMillis
                    showPicker = false
                    if (ms != null) setDue(Instant.ofEpochMilli(ms).atZone(ZoneOffset.UTC).toLocalDate())
                }) { Text("OK", color = Brand.accent) }
            },
            dismissButton = { TextButton(onClick = { showPicker = false }) { Text("Cancelar", color = Brand.gray) } },
        ) { DatePicker(state = state) }
    }
    if (showPrio) MenuDialog({ showPrio = false }) {
        for (lvl in 1..3) {
            OptionRow({ setPrio(lvl) }) {
                PriorityPill(lvl)
                Spacer(Modifier.width(12.dp))
                val hints = when (lvl) { 1 -> Phrases.prioHint1; 2 -> Phrases.prioHint2; else -> Phrases.prioHint3 }
                Text(Phrases.pick(hints, Math.abs(item.id.hashCode())), style = ts(14, color = Brand.gray))
            }
        }
        if (item.priority != null) OptionText("Sem prioridade") { setPrio(null) }
    }
}

@Composable
fun TodoScreen(store: Store) {
    val scope = rememberCoroutineScope()
    var newTitle by remember { mutableStateOf("") }
    var reaction by remember { mutableStateOf<String?>(null) }
    var reactionToken by remember { mutableIntStateOf(0) }
    var seed by remember { mutableIntStateOf(Random.nextInt(10_000)) }
    val baseSeed = remember { Random.nextInt(10_000) }

    LaunchedEffect(Unit) { while (true) { delay(90_000); seed += 1 } }

    fun react(text: String) {
        reaction = text
        reactionToken += 1
        val t = reactionToken
        scope.launch { delay(3500); if (reactionToken == t) reaction = null }
    }

    val today = LocalDate.now()
    val sorted = store.sorted()
    val todayItems = sorted.filter { it.due == null || it.due <= today }
    val futureDays = sorted.filter { it.due != null && it.due > today }
        .groupBy { it.due!! }.toSortedMap().map { it.key to it.value }
    val pending = todayItems.size
    val overdueCount = todayItems.count { it.due != null && it.due < today }
    val doneToday = store.doneToday

    fun sectionLabel(day: LocalDate): String {
        val l = dueLabel(day)
        val k = day.toEpochDay().toInt()
        if (l == "Amanhã") return Phrases.pick(Phrases.sectionTomorrow, baseSeed + k)
        return Phrases.fill(Phrases.pick(Phrases.sectionLater, baseSeed + k), data = l)
    }

    val assistantLine: String = run {
        reaction?.let { return@run it }
        val now = java.time.LocalDateTime.now()
        val hour = now.hour
        val wd = now.dayOfWeek.value % 7 + 1   // 1 dom ... 7 sáb
        val n = pending
        fun f(list: List<String>, k: Int) = Phrases.fill(Phrases.pick(list, seed + k), n = n)

        if (store.items.isEmpty() && doneToday == 0) return@run f(Phrases.idleEmpty, 1)
        if (todayItems.isEmpty()) return@run if (doneToday > 0) f(Phrases.allDone, 2) else f(Phrases.freeToday, 3)
        if (overdueCount > 0) {
            val list = if (overdueCount == 1) Phrases.overdueOne else Phrases.overdueMany
            return@run Phrases.fill(Phrases.pick(list, seed + 4), n = overdueCount)
        }
        if (todayItems.any { it.priority == 1 }) return@run f(Phrases.p1Today, 5)
        when (seed % 4) {
            0 -> {
                val list = if (hour < 5) Phrases.lateNight else if (hour < 12) Phrases.morning
                else if (hour < 14) Phrases.lunch else if (hour < 18) Phrases.afternoon else Phrases.evening
                return@run f(list, 6)
            }
            1 -> {
                if (wd == 2) return@run f(Phrases.monday, 7)
                if (wd == 6) return@run f(Phrases.friday, 7)
                if (wd == 1 || wd == 7) return@run f(Phrases.weekend, 7)
            }
        }
        when {
            n == 1 -> f(Phrases.one, 8)
            n <= 3 -> f(Phrases.few, 9)
            n <= 6 -> f(Phrases.some, 10)
            else -> f(Phrases.many, 11)
        }
    }

    val counterList = if (pending == 0) Phrases.counterZero else if (pending == 1) Phrases.counterOne else Phrases.counterMany
    val counterText = Phrases.fill(Phrases.pick(counterList, baseSeed + pending), n = pending)
    val placeholder = Phrases.pick(
        if (todayItems.isEmpty()) Phrases.placeholderEmpty else Phrases.placeholderBusy,
        seed + store.items.size + doneToday,
    )

    fun submit() {
        val raw = newTitle.trim()
        if (raw.isEmpty()) return
        val p = parseTask(raw)
        store.add(p)
        newTitle = ""
        seed += 1
        react(Phrases.added(p.due?.let { dueLabel(it) }, p.priority))
    }

    @Composable
    fun rowFor(entry: Item) {
        TodoRow(
            item = entry,
            onComplete = {
                store.complete(entry)
                seed += 1
                react(Phrases.completed(store.doneToday, store.items.none { x -> x.due == null || x.due <= LocalDate.now() }, entry.priority))
            },
            onDelete = {
                store.remove(entry)
                seed += 1
                react(Phrases.rand(Phrases.removed))
            },
            onChange = { store.update(it) },
            onNote = { react(it) },
        )
        Box(Modifier.fillMaxWidth().height(1.dp).background(Brand.border))
    }

    Column(Modifier.fillMaxSize().padding(horizontal = 24.dp).padding(top = 22.dp, bottom = 12.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            RMark(Modifier.size(22.dp))
            Spacer(Modifier.weight(1f))
            Text(counterText, style = ts(13, FontWeight.Medium, Brand.gray, -0.3f))
        }
        Spacer(Modifier.height(24.dp))
        Text(
            buildAnnotatedString {
                withStyle(SpanStyle(color = Color.White)) { append("Olá Ryan,") }
                withStyle(SpanStyle(color = Brand.gray)) { append(" esses são\nseus to-dos de hoje.") }
            },
            style = ts(28, FontWeight.Medium, spacing = -1.5f).copy(lineHeight = 31.sp),
        )
        Spacer(Modifier.height(16.dp))
        Text(
            noWidow(assistantLine),
            style = ts(15, color = Brand.accent, spacing = -0.2f).copy(lineHeight = 22.sp),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(24.dp))

        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(26.dp)).background(Brand.card)
                .border(1.dp, Brand.border, RoundedCornerShape(26.dp))
                .padding(start = 16.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.weight(1f)) {
                if (newTitle.isEmpty()) Text(placeholder, style = ts(15, color = Brand.gray), maxLines = 1)
                BasicTextField(
                    value = newTitle,
                    onValueChange = { newTitle = it },
                    singleLine = true,
                    textStyle = ts(15),
                    cursorBrush = SolidColor(Brand.accent),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(onSend = { submit() }),
                )
            }
            Box(
                Modifier.size(32.dp).clip(CircleShape).background(Brand.button).clickable { submit() },
                contentAlignment = Alignment.Center,
            ) {
                Canvas(Modifier.size(12.dp)) {
                    val w = 1.8.dp.toPx()
                    drawLine(Brand.ink, Offset(size.width / 2, size.height), Offset(size.width / 2, 0f), w, StrokeCap.Round)
                    drawLine(Brand.ink, Offset(0f, size.height * 0.45f), Offset(size.width / 2, 0f), w, StrokeCap.Round)
                    drawLine(Brand.ink, Offset(size.width, size.height * 0.45f), Offset(size.width / 2, 0f), w, StrokeCap.Round)
                }
            }
        }
        Spacer(Modifier.height(16.dp))

        if (store.items.isEmpty() && doneToday == 0) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    noWidow(Phrases.pick(Phrases.emptyBig, baseSeed)),
                    style = ts(15, color = Brand.gray).copy(lineHeight = 22.sp, textAlign = TextAlign.Center),
                )
            }
        } else {
            LazyColumn(Modifier.fillMaxSize()) {
                if (todayItems.isEmpty()) {
                    item(key = "empty") {
                        if (doneToday > 0) {
                            Column(
                                Modifier.fillMaxWidth().padding(vertical = if (futureDays.isEmpty()) 70.dp else 28.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Text(
                                    "$doneToday " + (if (doneToday == 1) "task concluída," else "tasks concluídas,"),
                                    style = ts(22, FontWeight.Medium, Color.White, -1f).copy(textAlign = TextAlign.Center),
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    "pode aproveitar seu dia!",
                                    style = ts(22, FontWeight.Medium, Brand.accent, -1f).copy(textAlign = TextAlign.Center),
                                )
                                Spacer(Modifier.height(10.dp))
                                Text(
                                    noWidow(Phrases.pick(Phrases.doneSub, baseSeed + doneToday)),
                                    style = ts(14, color = Brand.gray, spacing = -0.3f).copy(lineHeight = 20.sp, textAlign = TextAlign.Center),
                                )
                            }
                        } else {
                            Text(
                                noWidow(Phrases.pick(Phrases.noToday, baseSeed + 3)),
                                style = ts(15, color = Brand.gray).copy(lineHeight = 22.sp, textAlign = TextAlign.Center),
                                modifier = Modifier.fillMaxWidth().padding(vertical = 30.dp),
                            )
                        }
                    }
                }
                items(todayItems, key = { it.id }) { entry -> rowFor(entry) }
                for ((day, list) in futureDays) {
                    item(key = "sec-$day") {
                        Row(
                            Modifier.fillMaxWidth().padding(top = 24.dp, bottom = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Text(sectionLabel(day), style = ts(13, FontWeight.Medium, Brand.gray, -0.3f))
                            Box(Modifier.weight(1f).height(1.dp).background(Brand.border))
                        }
                    }
                    items(list, key = { it.id }) { entry -> rowFor(entry) }
                }
            }
        }
    }
}
