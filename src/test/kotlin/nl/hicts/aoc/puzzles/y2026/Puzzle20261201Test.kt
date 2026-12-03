package nl.hicts.aoc.puzzles.y2026

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Puzzle20261201Test {
    private val puzzle = Puzzle20261201("/examples/2026/20261201_input.txt")

    @Test
    fun `test puzzle 1 multiplications by top 3 descending`() {
        assertEquals(186276, puzzle.getMultiplicationsOfOrder(compareByDescending { it.value }))
    }

    @Test
    fun `test puzzle 2 multiplications by top 3 ascending`() {
        assertEquals(193050, puzzle.getMultiplicationsOfOrder(compareBy { it.value }))
    }
}
