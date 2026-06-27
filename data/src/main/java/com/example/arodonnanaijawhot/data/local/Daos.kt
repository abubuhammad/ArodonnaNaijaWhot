package com.example.arodonnanaijawhot.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.arodonnanaijawhot.data.model.GameSessionEntity
import com.example.arodonnanaijawhot.data.model.TransactionEntity
import com.example.arodonnanaijawhot.data.model.UserEntity
import com.example.arodonnanaijawhot.data.model.WalletEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Query("SELECT * FROM users WHERE userId = :userId")
    suspend fun getUserById(userId: String): UserEntity?

    @Query("SELECT * FROM users WHERE userId = :userId")
    fun getUserByIdFlow(userId: String): Flow<UserEntity?>

    @Update
    suspend fun updateUser(user: UserEntity)

    @Delete
    suspend fun deleteUser(user: UserEntity)
}

@Dao
interface WalletDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWallet(wallet: WalletEntity)

    @Query("SELECT * FROM wallets WHERE userId = :userId")
    suspend fun getWalletByUserId(userId: String): WalletEntity?

    @Query("SELECT * FROM wallets WHERE userId = :userId")
    fun getWalletByUserIdFlow(userId: String): Flow<WalletEntity?>

    @Update
    suspend fun updateWallet(wallet: WalletEntity)

    @Delete
    suspend fun deleteWallet(wallet: WalletEntity)
}

@Dao
interface TransactionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: TransactionEntity)

    @Query("SELECT * FROM transactions WHERE userId = :userId ORDER BY createdAt DESC")
    suspend fun getTransactionsByUserId(userId: String): List<TransactionEntity>

    @Query("SELECT * FROM transactions WHERE userId = :userId ORDER BY createdAt DESC LIMIT :limit")
    fun getTransactionsByUserIdFlow(userId: String, limit: Int = 50): Flow<List<TransactionEntity>>

    @Query("SELECT * FROM transactions WHERE id = :transactionId")
    suspend fun getTransactionById(transactionId: Long): TransactionEntity?

    @Update
    suspend fun updateTransaction(transaction: TransactionEntity)

    @Delete
    suspend fun deleteTransaction(transaction: TransactionEntity)
}

@Dao
interface GameSessionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGameSession(session: GameSessionEntity)

    @Query("SELECT * FROM game_sessions WHERE userId = :userId ORDER BY createdAt DESC")
    suspend fun getGameSessionsByUserId(userId: String): List<GameSessionEntity>

    @Query("SELECT * FROM game_sessions WHERE userId = :userId ORDER BY createdAt DESC LIMIT :limit")
    fun getGameSessionsByUserIdFlow(userId: String, limit: Int = 20): Flow<List<GameSessionEntity>>

    @Query("SELECT COUNT(*) FROM game_sessions WHERE userId = :userId AND won = 1")
    suspend fun getWinCountForUser(userId: String): Int

    @Update
    suspend fun updateGameSession(session: GameSessionEntity)

    @Delete
    suspend fun deleteGameSession(session: GameSessionEntity)
}
