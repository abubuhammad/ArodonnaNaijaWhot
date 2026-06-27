package com.example.arodonnanaijawhot.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Represents a user in the application.
 */
@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val userId: String,
    val email: String,
    val displayName: String,
    val createdAt: Long = System.currentTimeMillis(),
    val lastLoginAt: Long = System.currentTimeMillis(),
)

/**
 * Represents a wallet with NGN and crypto balances.
 */
@Entity(tableName = "wallets")
data class WalletEntity(
    @PrimaryKey
    val userId: String,
    val ngnBalance: Double = 0.0,
    val usdtBalance: Double = 0.0,
    val ethBalance: Double = 0.0,
    val updatedAt: Long = System.currentTimeMillis(),
)

/**
 * Represents a transaction (deposit, withdrawal, or stake settlement).
 */
@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: String,
    val type: String, // DEPOSIT, WITHDRAWAL, STAKE_LOCK, STAKE_SETTLEMENT
    val amount: Double,
    val currency: String, // NGN, USDT, ETH
    val status: String, // PENDING, COMPLETED, FAILED
    val transactionHash: String? = null,
    val metadata: String? = null, // JSON string for additional data
    val createdAt: Long = System.currentTimeMillis(),
    val completedAt: Long? = null,
)

/**
 * Represents a game session for historical tracking.
 */
@Entity(tableName = "game_sessions")
data class GameSessionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val sessionId: String,
    val userId: String,
    val gameMode: String, // CASUAL, STAKING, TOURNAMENT
    val opponentNames: String, // Comma-separated
    val won: Boolean,
    val roundsPlayed: Int,
    val totalScore: Int,
    val stakeAmount: Double? = null,
    val stakeCurrency: String? = null,
    val winnings: Double? = null,
    val createdAt: Long = System.currentTimeMillis(),
)
