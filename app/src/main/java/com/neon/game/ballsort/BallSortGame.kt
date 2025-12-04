package com.neon.game.ballsort

/**
 * Pure logic for Ball Sort puzzle (no Android/Compose types).
 * Tubes hold integer color ids; capacity defaults to 4 slots per tube.
 */
class BallSortGame(
    private val capacity: Int = 4
)
{
    /**
    * Generate a shuffled level with N colors and two empty tubes.
    * The level is not guaranteed to be optimally minimal but avoids overfilling.
    */
    fun generateLevel(level: Int): List<MutableList<Int>> {
        val colorCount = (level / 2 + 2).coerceAtMost(6)
        val colors = (0 until colorCount).flatMap { List(capacity) { it } }.toMutableList()
        val tubeCount = colorCount + 2 // add two empty tubes for maneuvering

        val tubes = MutableList(tubeCount) { mutableListOf<Int>() }
        colors.shuffle()
        colors.forEachIndexed { index, color ->
            tubes[index % tubeCount].add(color)
        }
        return tubes
    }

    fun isValidMove(tubes: List<List<Int>>, from: Int, to: Int): Boolean {
        if (from == to) return false
        if (from !in tubes.indices || to !in tubes.indices) return false
        if (tubes[from].isEmpty()) return false
        if (tubes[to].size >= capacity) return false

        val ball = tubes[from].last()
        val target = tubes[to]
        return target.isEmpty() || target.last() == ball
    }

    fun move(tubes: List<List<Int>>, from: Int, to: Int): List<MutableList<Int>> {
        val snapshot = tubes.map { it.toMutableList() }.toMutableList()
        val ball = snapshot[from].removeLast()
        snapshot[to].add(ball)
        return snapshot
    }

    fun isSolved(tubes: List<List<Int>>): Boolean {
        return tubes.all { tube ->
            tube.isEmpty() || (tube.size == capacity && tube.distinct().size == 1)
        }
    }
}
