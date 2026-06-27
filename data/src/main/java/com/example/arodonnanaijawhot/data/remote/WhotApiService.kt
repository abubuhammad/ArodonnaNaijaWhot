package com.example.arodonnanaijawhot.data.remote

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Header

/**
 * REST API service for Whot game backend.
 *
 * Handles:
 * - Authentication
 * - Wallet operations
 * - Staking and settlement
 * - Matchmaking
 * - Game results
 */
interface WhotApiService {

    // Authentication endpoints
    @POST("api/v1/auth/signup")
    suspend fun signUp(@Body request: SignUpRequest): AuthResponse

    @POST("api/v1/auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("api/v1/auth/refresh")
    suspend fun refreshToken(@Header("Authorization") token: String): TokenResponse

    // Wallet endpoints
    @GET("api/v1/wallet/{userId}")
    suspend fun getWallet(
        @Path("userId") userId: String,
        @Header("Authorization") token: String,
    ): WalletResponse

    @POST("api/v1/wallet/{userId}/deposit")
    suspend fun initiateFiatDeposit(
        @Path("userId") userId: String,
        @Body request: DepositRequest,
        @Header("Authorization") token: String,
    ): DepositResponse

    @POST("api/v1/wallet/{userId}/crypto-address")
    suspend fun getCryptoDepositAddress(
        @Path("userId") userId: String,
        @Body request: CryptoAddressRequest,
        @Header("Authorization") token: String,
    ): CryptoAddressResponse

    @POST("api/v1/wallet/{userId}/withdraw")
    suspend fun initiateWithdrawal(
        @Path("userId") userId: String,
        @Body request: WithdrawalRequest,
        @Header("Authorization") token: String,
    ): WithdrawalResponse

    @GET("api/v1/wallet/{userId}/transactions")
    suspend fun getTransactionHistory(
        @Path("userId") userId: String,
        @Header("Authorization") token: String,
    ): TransactionHistoryResponse

    // Staking endpoints
    @POST("api/v1/stake/lock")
    suspend fun lockStakeAmount(
        @Body request: LockStakeRequest,
        @Header("Authorization") token: String,
    ): LockStakeResponse

    @POST("api/v1/stake/settle")
    suspend fun settleStake(
        @Body request: SettleStakeRequest,
        @Header("Authorization") token: String,
    ): SettleStakeResponse

    // Matchmaking endpoints
    @POST("api/v1/matchmaking/queue")
    suspend fun joinMatchmakingQueue(
        @Body request: MatchmakingRequest,
        @Header("Authorization") token: String,
    ): MatchmakingResponse

    @GET("api/v1/matchmaking/status/{queueId}")
    suspend fun getMatchmakingStatus(
        @Path("queueId") queueId: String,
        @Header("Authorization") token: String,
    ): MatchmakingStatusResponse

    // Game endpoints
    @POST("api/v1/game/result")
    suspend fun submitGameResult(
        @Body request: GameResultRequest,
        @Header("Authorization") token: String,
    ): GameResultResponse

    @GET("api/v1/game/leaderboard")
    suspend fun getLeaderboard(): LeaderboardResponse
}

// Request/Response Models

data class SignUpRequest(
    val email: String,
    val password: String,
    val displayName: String,
)

data class LoginRequest(
    val email: String,
    val password: String,
)

data class AuthResponse(
    val userId: String,
    val email: String,
    val displayName: String,
    val token: String,
    val refreshToken: String,
)

data class TokenResponse(
    val token: String,
)

data class WalletResponse(
    val userId: String,
    val ngnBalance: Double,
    val usdtBalance: Double,
    val ethBalance: Double,
)

data class DepositRequest(
    val amount: Double,
    val currency: String,
    val paymentMethod: String, // PAYSTACK, FLUTTERWAVE
)

data class DepositResponse(
    val transactionId: String,
    val status: String,
    val paymentUrl: String? = null,
)

data class CryptoAddressRequest(
    val cryptocurrency: String, // USDT, ETH
)

data class CryptoAddressResponse(
    val address: String,
    val qrCode: String?,
    val minimumAmount: Double,
)

data class WithdrawalRequest(
    val amount: Double,
    val currency: String,
    val destinationAddress: String,
)

data class WithdrawalResponse(
    val transactionId: String,
    val status: String,
)

data class TransactionHistoryResponse(
    val transactions: List<TransactionRecord>,
)

data class TransactionRecord(
    val id: String,
    val type: String,
    val amount: Double,
    val currency: String,
    val status: String,
    val createdAt: Long,
)

data class LockStakeRequest(
    val gameSessionId: String,
    val amount: Double,
    val currency: String,
)

data class LockStakeResponse(
    val escrowId: String,
    val status: String,
)

data class SettleStakeRequest(
    val escrowId: String,
    val winnerId: String,
    val loserIds: List<String>,
    val proof: String, // Signed game result
)

data class SettleStakeResponse(
    val status: String,
    val winnerPayout: Double,
    val adminFee: Double,
)

data class MatchmakingRequest(
    val gameMode: String, // CASUAL, STAKING, TOURNAMENT
    val stakeAmount: Double? = null,
    val stakeCurrency: String? = null,
)

data class MatchmakingResponse(
    val queueId: String,
    val position: Int,
)

data class MatchmakingStatusResponse(
    val queueId: String,
    val status: String, // WAITING, MATCHED, ABANDONED
    val opponentId: String? = null,
)

data class GameResultRequest(
    val gameSessionId: String,
    val winnerId: String,
    val roundScores: Map<String, Int>,
    val proof: String,
)

data class GameResultResponse(
    val recorded: Boolean,
    val message: String,
)

data class LeaderboardResponse(
    val entries: List<LeaderboardEntry>,
)

data class LeaderboardEntry(
    val rank: Int,
    val userId: String,
    val displayName: String,
    val wins: Int,
    val totalScore: Int,
    val winRate: Double,
)
