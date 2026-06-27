package com.example.arodonnanaijawhot.data.repository

import com.example.arodonnanaijawhot.data.local.UserDao
import com.example.arodonnanaijawhot.data.local.WalletDao
import com.example.arodonnanaijawhot.data.local.TransactionDao
import com.example.arodonnanaijawhot.data.model.UserEntity
import com.example.arodonnanaijawhot.data.model.WalletEntity
import com.example.arodonnanaijawhot.data.model.TransactionEntity
import com.example.arodonnanaijawhot.data.remote.WhotApiService
import com.example.arodonnanaijawhot.data.remote.LoginRequest
import com.example.arodonnanaijawhot.data.remote.SignUpRequest
import com.example.arodonnanaijawhot.data.remote.DepositRequest
import com.example.arodonnanaijawhot.data.remote.WithdrawalRequest
import com.example.arodonnanaijawhot.core.util.Result
import kotlinx.coroutines.flow.Flow
import timber.log.Timber

/**
 * Repository for authentication operations.
 * Bridges between local and remote data sources.
 */
class AuthRepository(
    private val apiService: WhotApiService,
    private val userDao: UserDao,
) {

    /**
     * Signs up a new user.
     */
    suspend fun signUp(email: String, password: String, displayName: String): Result<String> = try {
        val response = apiService.signUp(SignUpRequest(email, password, displayName))
        val userEntity = UserEntity(
            userId = response.userId,
            email = response.email,
            displayName = response.displayName,
        )
        userDao.insertUser(userEntity)
        Timber.d("User signed up: ${response.userId}")
        Result.Success(response.token)
    } catch (e: Exception) {
        Timber.e(e, "Sign up failed")
        Result.Error(e)
    }

    /**
     * Logs in an existing user.
     */
    suspend fun login(email: String, password: String): Result<String> = try {
        val response = apiService.login(LoginRequest(email, password))
        val userEntity = UserEntity(
            userId = response.userId,
            email = response.email,
            displayName = response.displayName,
        )
        userDao.insertUser(userEntity)
        Timber.d("User logged in: ${response.userId}")
        Result.Success(response.token)
    } catch (e: Exception) {
        Timber.e(e, "Login failed")
        Result.Error(e)
    }

    /**
     * Gets the current user by ID.
     */
    suspend fun getUser(userId: String): Result<UserEntity> = try {
        val user = userDao.getUserById(userId)
        if (user != null) {
            Result.Success(user)
        } else {
            Result.Error(Exception("User not found"))
        }
    } catch (e: Exception) {
        Result.Error(e)
    }

    /**
     * Gets the current user as a Flow for reactive updates.
     */
    fun getUserFlow(userId: String): Flow<UserEntity?> = userDao.getUserByIdFlow(userId)
}

/**
 * Repository for wallet operations.
 * Handles balance management, deposits, withdrawals, and transaction history.
 */
class WalletRepository(
    private val apiService: WhotApiService,
    private val walletDao: WalletDao,
    private val transactionDao: TransactionDao,
) {

    /**
     * Fetches wallet from API and updates local cache.
     */
    suspend fun refreshWallet(userId: String, token: String): Result<WalletEntity> = try {
        val response = apiService.getWallet(userId, "Bearer $token")
        val walletEntity = WalletEntity(
            userId = userId,
            ngnBalance = response.ngnBalance,
            usdtBalance = response.usdtBalance,
            ethBalance = response.ethBalance,
        )
        walletDao.insertWallet(walletEntity)
        Timber.d("Wallet refreshed for user: $userId")
        Result.Success(walletEntity)
    } catch (e: Exception) {
        Timber.e(e, "Failed to refresh wallet")
        Result.Error(e)
    }

    /**
     * Gets wallet from local cache.
     */
    suspend fun getWallet(userId: String): Result<WalletEntity> = try {
        val wallet = walletDao.getWalletByUserId(userId)
        if (wallet != null) {
            Result.Success(wallet)
        } else {
            Result.Error(Exception("Wallet not found"))
        }
    } catch (e: Exception) {
        Result.Error(e)
    }

    /**
     * Gets wallet as a Flow for reactive updates.
     */
    fun getWalletFlow(userId: String): Flow<WalletEntity?> = walletDao.getWalletByUserIdFlow(userId)

    /**
     * Initiates a fiat deposit.
     */
    suspend fun initiateFiatDeposit(
        userId: String,
        amount: Double,
        currency: String,
        paymentMethod: String,
        token: String,
    ): Result<String> = try {
        val response = apiService.initiateFiatDeposit(
            userId,
            DepositRequest(amount, currency, paymentMethod),
            "Bearer $token",
        )
        // Record transaction locally
        val transaction = TransactionEntity(
            userId = userId,
            type = "DEPOSIT",
            amount = amount,
            currency = currency,
            status = response.status,
            metadata = "{\"paymentMethod\": \"$paymentMethod\"}",
        )
        transactionDao.insertTransaction(transaction)
        Timber.d("Deposit initiated: ${response.transactionId}")
        Result.Success(response.transactionId)
    } catch (e: Exception) {
        Timber.e(e, "Deposit initiation failed")
        Result.Error(e)
    }

    /**
     * Gets crypto deposit address for a given cryptocurrency.
     */
    suspend fun getCryptoDepositAddress(
        userId: String,
        cryptocurrency: String,
        token: String,
    ): Result<String> = try {
        val response = apiService.getCryptoDepositAddress(
            userId,
            com.example.arodonnanaijawhot.data.remote.CryptoAddressRequest(cryptocurrency),
            "Bearer $token",
        )
        Timber.d("Crypto address generated for $cryptocurrency")
        Result.Success(response.address)
    } catch (e: Exception) {
        Timber.e(e, "Failed to get crypto address")
        Result.Error(e)
    }

    /**
     * Initiates a withdrawal.
     */
    suspend fun initiateWithdrawal(
        userId: String,
        amount: Double,
        currency: String,
        destinationAddress: String,
        token: String,
    ): Result<String> = try {
        val response = apiService.initiateWithdrawal(
            userId,
            WithdrawalRequest(amount, currency, destinationAddress),
            "Bearer $token",
        )
        // Record transaction locally
        val transaction = TransactionEntity(
            userId = userId,
            type = "WITHDRAWAL",
            amount = amount,
            currency = currency,
            status = response.status,
        )
        transactionDao.insertTransaction(transaction)
        Timber.d("Withdrawal initiated: ${response.transactionId}")
        Result.Success(response.transactionId)
    } catch (e: Exception) {
        Timber.e(e, "Withdrawal initiation failed")
        Result.Error(e)
    }

    /**
     * Gets transaction history for a user.
     */
    suspend fun getTransactionHistory(userId: String, token: String): Result<List<TransactionEntity>> = try {
        val response = apiService.getTransactionHistory(userId, "Bearer $token")
        // Update local cache
        response.transactions.forEach { record ->
            val entity = TransactionEntity(
                userId = userId,
                type = record.type,
                amount = record.amount,
                currency = record.currency,
                status = record.status,
                createdAt = record.createdAt,
            )
            transactionDao.insertTransaction(entity)
        }
        val localTransactions = transactionDao.getTransactionsByUserId(userId)
        Result.Success(localTransactions)
    } catch (e: Exception) {
        Timber.e(e, "Failed to fetch transaction history")
        Result.Error(e)
    }

    /**
     * Gets transaction history as a Flow.
     */
    fun getTransactionHistoryFlow(userId: String, limit: Int = 50): Flow<List<TransactionEntity>> =
        transactionDao.getTransactionsByUserIdFlow(userId, limit)
}

/**
 * Repository for staking operations.
 * Handles escrow locking and stake settlement.
 */
class StakingRepository(
    private val apiService: WhotApiService,
) {

    /**
     * Locks stake amount in escrow.
     */
    suspend fun lockStake(
        gameSessionId: String,
        amount: Double,
        currency: String,
        token: String,
    ): Result<String> = try {
        val response = apiService.lockStakeAmount(
            com.example.arodonnanaijawhot.data.remote.LockStakeRequest(gameSessionId, amount, currency),
            "Bearer $token",
        )
        Timber.d("Stake locked: ${response.escrowId}")
        Result.Success(response.escrowId)
    } catch (e: Exception) {
        Timber.e(e, "Failed to lock stake")
        Result.Error(e)
    }

    /**
     * Settles stake after game completion.
     */
    suspend fun settleStake(
        escrowId: String,
        winnerId: String,
        loserIds: List<String>,
        proof: String,
        token: String,
    ): Result<Double> = try {
        val response = apiService.settleStake(
            com.example.arodonnanaijawhot.data.remote.SettleStakeRequest(escrowId, winnerId, loserIds, proof),
            "Bearer $token",
        )
        Timber.d("Stake settled. Winner payout: ${response.winnerPayout}")
        Result.Success(response.winnerPayout)
    } catch (e: Exception) {
        Timber.e(e, "Failed to settle stake")
        Result.Error(e)
    }
}
