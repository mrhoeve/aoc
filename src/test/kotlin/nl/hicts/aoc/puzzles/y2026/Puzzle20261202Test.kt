package nl.hicts.aoc.puzzles.y2026

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Puzzle20261202Test {
    private val puzzle = Puzzle20261202()

    @Test
    fun `test puzzle 1 calculate distance in order`() {
        assertEquals(16, puzzle.calculateDistance("obbvb"))
        assertEquals(11, puzzle.calculateDistance("roygbv"))
        assertEquals(30, puzzle.calculateDistance("vbgyor"))
        assertEquals(35, puzzle.calculateDistance("vvvvvv"))
    }

    @Test
    fun `test puzzle 2 calculate distance by rearrangement`() {
        puzzle.rearrangeInputList()
        assertEquals(32, puzzle.calculateDistance(puzzle.rearrangeInputList("rybryb")))
        assertEquals(33, puzzle.calculateDistance(puzzle.rearrangeInputList("vrvbvg")))
        assertEquals(55, puzzle.calculateDistance(puzzle.rearrangeInputList("groovyyoyo")))
        assertEquals(103, puzzle.calculateDistance(puzzle.rearrangeInputList("roygbvroygbvroygbv")))
    }
}
