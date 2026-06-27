package com.example.arodonnanaijawhot.domain.usecase

import com.example.arodonnanaijawhot.gameengine.GameEngine
import com.example.arodonnanaijawhot.gameengine.model.Player
import javax.inject.Inject

/**
 * Use case for creating a new Whot game.
 */
class CreateGameUseCase @Inject constructor() {
    fun createOfflineGame(
        players: List<Player>,
        handSize: Int = 5,
    ): GameEngine {
        val engine = GameEngine(players, handSize)
        engine.startGame()
        return engine
    }

    fun createCasualGame(humanPlayer: Player, aiPlayer: Player): GameEngine {
        return createOfflineGame(listOf(humanPlayer, aiPlayer), handSize = 5)
    }

    fun createStakingGame(player1: Player, player2: Player): GameEngine {
        return createOfflineGame(listOf(player1, player2), handSize = 6)
    }

    fun createTournamentGame(players: List<Player>): GameEngine {
        require(players.size >= 4) { "Tournament requires at least 4 players" }
        return createOfflineGame(players, handSize = 7)
    }
}
