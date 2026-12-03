package nl.hicts.aoc.puzzles

import nl.hicts.aoc.interfaces.Puzzle

abstract class PuzzleBase: Puzzle {
    protected fun readFile(resourcePath: String): List<String> {
        val stream = checkNotNull(javaClass.getResourceAsStream(resourcePath)) {
            "Resource '$resourcePath' niet gevonden op het classpath"
        }
        return stream.bufferedReader().use { it.readLines() }
    }}
