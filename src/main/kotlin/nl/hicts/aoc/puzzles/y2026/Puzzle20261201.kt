package nl.hicts.aoc.puzzles.y2026

import nl.hicts.aoc.annotations.Day
import nl.hicts.aoc.puzzles.PuzzleBase

@Day("20261201")
class Puzzle20261201(
    fileName: String = "/2026/20261201_input.txt"
) : PuzzleBase() {
    val inputList = readFile(fileName).mapNotNull { it.toIntOrNull() }

    override fun part1() {
        println(getMultiplicationsOfOrder(compareByDescending { it.value }))
    }

    override fun part2() {
        println(getMultiplicationsOfOrder(compareBy { it.value }))
    }

    fun getMultiplicationsOfOrder(order: Comparator<Map.Entry<Int, Int>>): Int =
        getTopThree(order)
            .map { it.key }
            .reduce { acc, i -> acc * i }

    private fun getTopThree(
        order: Comparator<Map.Entry<Int, Int>>
    ): List<Map.Entry<Int, Int>> {
        return inputList.groupingBy { it }.eachCount()
            .entries
            .sortedWith(order)
            .take(3)

    }
}
