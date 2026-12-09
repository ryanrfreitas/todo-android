package com.ryan.todo

import java.text.Normalizer
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import java.util.UUID

data class Item(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val due: LocalDate? = null,
    val priority: Int? = null,
)

data class Parsed(val title: String, val due: LocalDate?, val priority: Int?)

/** Lê "amanhã", "hoje", "segunda que vem", "semana que vem" e p1/p2/p3 no meio do texto. */
fun parseTask(input: String): Parsed {
    var s = input
    var due: LocalDate? = null
    var priority: Int? = null
    val today = LocalDate.now()

    fun extract(pattern: String): List<String>? {
        val re = Regex("(?<![\\p{L}\\p{N}])" + pattern + "(?![\\p{L}\\p{N}])", RegexOption.IGNORE_CASE)
        val m = re.find(s) ?: return null
        s = s.replaceRange(m.range, " ")
        return m.groupValues
    }

    extract("p([123])")?.let { priority = it[1].toInt() }

    if (extract("semana\\s+que\\s+vem") != null) {
        due = today.plusDays(7)
    } else {
        val g = extract("(segunda|terça|terca|quarta|quinta|sexta|sábado|sabado|domingo)(?:-feira)?(?:\\s+que\\s+vem)?")
        if (g != null) {
            val name = Normalizer.normalize(g[1], Normalizer.Form.NFD)
                .replace(Regex("\\p{M}+"), "").lowercase()
            val target = when (name) {
                "segunda" -> DayOfWeek.MONDAY
                "terca" -> DayOfWeek.TUESDAY
                "quarta" -> DayOfWeek.WEDNESDAY
                "quinta" -> DayOfWeek.THURSDAY
                "sexta" -> DayOfWeek.FRIDAY
                "sabado" -> DayOfWeek.SATURDAY
                else -> DayOfWeek.SUNDAY
            }
            var diff = (target.value - today.dayOfWeek.value + 7) % 7
            if (diff == 0) diff = 7
            due = today.plusDays(diff.toLong())
        } else if (extract("amanh[ãa]") != null) {
            due = today.plusDays(1)
        } else if (extract("hoje") != null) {
            due = today
        }
    }

    var title = s.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }.joinToString(" ")
    if (title.isEmpty()) title = input.trim()
    return Parsed(title, due, priority)
}

private val labelFmt = DateTimeFormatter.ofPattern("EEE d MMM", Locale("pt", "BR"))

fun dueLabel(d: LocalDate): String {
    val today = LocalDate.now()
    return when (d) {
        today -> "Hoje"
        today.plusDays(1) -> "Amanhã"
        today.minusDays(1) -> "Ontem"
        else -> labelFmt.format(d).replace(".", "")
    }
}

/** Cola as duas últimas palavras para nunca sobrar uma palavra sozinha na última linha. */
fun noWidow(s: String): String {
    val i = s.lastIndexOf(' ')
    if (i < 0) return s
    return s.substring(0, i) + " " + s.substring(i + 1)
}
