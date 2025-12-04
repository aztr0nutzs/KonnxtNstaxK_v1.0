package com.neon.game.multiplier

import org.junit.Assert.*
import org.junit.Test

class MultiplierGameTest {

    @Test
    fun `drop fills board and ends game when full`() {
        val game = MultiplierGame(rows = 1, cols = 2, baseScore = 1, maxLives = 3)
        game.setMultiplier(1)
        var state = game.state()
        repeat(10) { attempt ->
            state = game.drop(attempt % 2)
            if (state.isGameOver) return@repeat
        }
        assertTrue(state.isGameOver) // board full or lives depleted ends game
    }

    @Test
    fun `hazard reduces lives`() {
        val game = MultiplierGame(rows = 1, cols = 1, baseScore = 1, maxLives = 1)
        game.setMultiplier(10) // high hazard chance
        var state = game.state()
        repeat(100) {
            state = game.drop(0)
            if (state.lives < 1) return@repeat
        }
        assertTrue("Expected at least one hazard to consume a life", state.lives < 1)
        assertEquals(state.lives == 0, state.isGameOver)
    }

    @Test
    fun `cash out ends game`() {
        val game = MultiplierGame()
        val state = game.cashOut()
        assertTrue(state.isGameOver)
    }
}
