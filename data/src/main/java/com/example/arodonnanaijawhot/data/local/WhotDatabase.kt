package com.example.arodonnanaijawhot.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.arodonnanaijawhot.data.model.GameSessionEntity
import com.example.arodonnanaijawhot.data.model.TransactionEntity
import com.example.arodonnanaijawhot.data.model.UserEntity
import com.example.arodonnanaijawhot.data.model.WalletEntity

/**
 * Room database for local caching of user data, wallets, and transaction history.
 */
@Database(
    entities = [
        UserEntity::class,
        WalletEntity::class,
        TransactionEntity::class,
        GameSessionEntity::class,
    ],
    version = 1,
)
abstract class WhotDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun walletDao(): WalletDao
    abstract fun transactionDao(): TransactionDao
    abstract fun gameSessionDao(): GameSessionDao

    companion object {
        const val DATABASE_NAME = "whot_database"
    }
}
