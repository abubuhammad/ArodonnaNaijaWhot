package com.example.arodonnanaijawhot.domain.model

import com.example.arodonnanaijawhot.gameengine.model.Player

/**
 * Represents a tournament configuration and state.
 */
data class Tournament(
    val id: String,
    val name: String,
    val players: List<Player>,
    val roundsPerPlayer: Int,
    val entryFee: Double,
    val currency: String,
    val currentRound: Int,
    val isActive: Boolean,
    val roundScores: Map<String, Int>, // playerId -> cumulative score
    val createdAt: Long = System.currentTimeMillis(),
)

/**
 * Represents a staking configuration for a 2-player game.
 */
data class StakingGame(
    val id: String,
    val player1Id: String,
    val player2Id: String,
    val stakeAmount: Double,
    val currency: String, // NGN or crypto
    val winnerId: String? = null,
    val winnerPayout: Double? = null,
    val adminFee: Double? = null,
    val createdAt: Long = System.currentTimeMillis(),
)

/**
 * Represents a casual game session (no money involved).
 */
data class CasualGame(
    val id: String,
    val player1: Player,
    val player2: Player,
    val winner: Player? = null,
    val createdAt: Long = System.currentTimeMillis(),
)

/**
 * Represents game session history for a user.
 */
data class GameHistory(
    val sessionId: String,
    val gameMode: String, // CASUAL, STAKING, TOURNAMENT
    val opponentNames: List<String>,
    val won: Boolean,
    val roundsPlayed: Int,
    val totalScore: Int,
    val stakeAmount: Double? = null,
    val winnings: Double? = null,
    val createdAt: Long,
)
