package nl.hicts.aoc

import io.github.classgraph.ClassGraph
import nl.hicts.aoc.annotations.Day
import nl.hicts.aoc.interfaces.Puzzle
import java.lang.reflect.Constructor
import java.time.LocalDate
import java.time.Month
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.Locale

fun main() {
    val puzzles = findPuzzles()
    println("Advent of Code")
    println()

    if (puzzles.isEmpty()) {
        println("Geen puzzels gevonden. Voeg een klasse met @Day toe in het package nl.hicts.aoc.puzzles.")
        return
    }

    val years = puzzles.keys.map { it.year }.distinct().sorted()
    val year = choose("Welk jaar?", "Beschikbare jaren", years, years.joinToString()) ?: return

    val days = puzzles.keys.filter { it.year == year }.map { it.dayOfMonth }.sorted()
    val day = choose("Welke dag?", "Beschikbare dagen in december $year", days, dayRanges(days)) ?: return

    val date = LocalDate.of(year, Month.DECEMBER, day)
    val puzzle = puzzles.getValue(date).newInstance()
    println()
    println(date.format(DateTimeFormatter.ofPattern("d MMMM uuuu", Locale.forLanguageTag("nl-NL"))))
    puzzle.part1()
    puzzle.part2()
}

private fun findPuzzles(): Map<LocalDate, Constructor<out Puzzle>> = ClassGraph()
    .acceptPackages("nl.hicts.aoc.puzzles")
    .enableClassInfo()
    .enableAnnotationInfo()
    .scan()
    .use { scan ->
        buildMap {
            for (info in scan.getClassesWithAnnotation(Day::class.java.name)) {
                val type = info.loadClass()
                val date = puzzleDate(type)
                require(date !in this) { "Meerdere puzzelklassen voor $date, waaronder ${type.name}." }
                require(Puzzle::class.java.isAssignableFrom(type) && !info.isAbstract) {
                    "${type.name} moet een concrete klasse zijn die Puzzle implementeert."
                }
                val constructor = try {
                    type.asSubclass(Puzzle::class.java).getConstructor()
                } catch (exception: NoSuchMethodException) {
                    throw IllegalArgumentException(
                        "${type.name} heeft een publieke constructor zonder parameters nodig.",
                        exception,
                    )
                }
                put(date, constructor)
            }
        }
    }

private fun puzzleDate(type: Class<*>): LocalDate {
    val value = type.getAnnotation(Day::class.java).value
    val message = "Ongeldige @Day-datum '$value' op ${type.name}. Gebruik een datum in december als yyyyMMdd."
    require(value.length == 8) { message }
    val date = try {
        LocalDate.parse(value, DateTimeFormatter.BASIC_ISO_DATE)
    } catch (exception: DateTimeParseException) {
        throw IllegalArgumentException(message, exception)
    }
    require(date.year > 0 && date.month == Month.DECEMBER) { message }
    return date
}

private fun choose(prompt: String, label: String, choices: List<Int>, display: String): Int? {
    val default = choices.last()
    println("$label: $display")
    while (true) {
        print("$prompt [$default] ")
        System.out.flush()
        val input = readlnOrNull()?.trim() ?: return null
        if (input.isEmpty()) return default
        val choice = input.toIntOrNull()
        if (choice != null && choice in choices) return choice
        println("Ongeldige keuze. $label: $display")
    }
}

private fun dayRanges(days: List<Int>): String {
    val ranges = mutableListOf<String>()
    var start = days.first()
    var end = start
    for (day in days.drop(1)) {
        if (day != end + 1) {
            ranges.add(formatRange(start, end))
            start = day
        }
        end = day
    }
    ranges.add(formatRange(start, end))
    return ranges.joinToString()
}

private fun formatRange(start: Int, end: Int): String =
    if (start == end) start.toString() else "$start - $end"
