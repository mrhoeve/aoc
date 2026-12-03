package nl.hicts.aoc.puzzles.y2026

import nl.hicts.aoc.annotations.Day
import nl.hicts.aoc.puzzles.PuzzleBase

@Day("20261202")
class Puzzle20261202(
    fileName: String = "/2026/20261202_input.txt"
) : PuzzleBase() {
    val inputList = readFile(fileName).first()
    val waypointOrder = "roygbv"

    override fun part1() {
        println("Calculated distance part 1: ${calculateDistance()}")
    }

    override fun part2() {
        println("Calculated distance part 2: ${calculateDistance(rearrangeInputList())}")
    }

    fun calculateDistance(list: String = inputList): Int {
        var currentPosition = 0
        var totalDistance = 0
        list.toCharArray().forEach { currentInstruction ->
            val foundAt = waypointOrder.indexOf(currentInstruction, 0, true)
            if (foundAt < currentPosition) {
                totalDistance += (waypointOrder.length - currentPosition) + foundAt
            }
            if (foundAt == currentPosition) {
                totalDistance += waypointOrder.length
            }
            if (foundAt > currentPosition) {
                totalDistance += (foundAt - currentPosition)
            }
            currentPosition = foundAt
        }

        return totalDistance
    }

    fun rearrangeInputList(list: String = inputList): String {
        val newInstructions = StringBuilder()
        val occurrencesOfInstruction = list.lowercase().groupingBy { it }.eachCount()
        occurrencesOfInstruction['r']?.let { occurrences -> newInstructions.append("r".repeat(occurrences)) }
        waypointOrder.takeLast(waypointOrder.length - 1).reversed().forEach { instruction ->
            occurrencesOfInstruction[instruction]?.let { occurrences ->
                newInstructions.append(
                    "$instruction".repeat(
                        occurrences
                    )
                )
            }

        }
        return newInstructions.toString()
    }
}
