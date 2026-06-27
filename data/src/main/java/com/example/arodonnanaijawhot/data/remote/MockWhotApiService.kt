package com.example.arodonnanaijawhot.data.remote

import kotlinx.coroutines.delay
import java.util.UUID

/**
 * A mock implementation of [WhotApiService] for local testing and development.
 * This avoids "unable to resolve host" errors when no backend is available.
 */
class MockWhotApiService : WhotApiService {

    override suspend fun signUp(request: SignUpRequest): AuthResponse {
        delay(1000) // Simulate network delay
        return AuthResponse(
            userId = UUID.randomUUID().toString(),
            email = request.email,
            displayName = request.displayName,
            token = "mock_token_${UUID.randomUUID()}",
            refreshToken = "mock_refresh_token",
        )
    }

    override suspend fun login(request: LoginRequest): AuthResponse {
        delay(1000)
        return AuthResponse(
            userId = "mock_user_123",
            email = request.email,
            displayName = "Mock User",
            token = "mock_token_${UUID.randomUUID()}",
            refreshToken = "mock_refresh_token",
        )
    }

    override suspend fun refreshToken(token: String): TokenResponse {
        return TokenResponse(token = "new_mock_token")
    }

    override suspend fun getWallet(userId: String, token: String): WalletResponse {
        return WalletResponse(
            userId = userId,
            ngnBalance = 50000.0,
            usdtBalance = 100.0,
            ethBalance = 0.05,
        )
    }

    override suspend fun initiateFiatDeposit(
        userId: String,
        request: DepositRequest,
        token: String
    ): DepositResponse {
        return DepositResponse(
            transactionId = "tx_${UUID.randomUUID()}",
            status = "PENDING",
            paymentUrl = "https://mock-payment-url.com",
        )
    }

    override suspend fun getCryptoDepositAddress(
        userId: String,
        request: CryptoAddressRequest,
        token: String
    ): CryptoAddressResponse {
        return CryptoAddressResponse(
            address = "0xMockAddress1234567890abcdef",
            qrCode = null,
            minimumAmount = 10.0,
        )
    }

    override suspend fun initiateWithdrawal(
        userId: String,
        request: WithdrawalRequest,
        token: String
    ): WithdrawalResponse {
        return WithdrawalResponse(
            transactionId = "tx_withdraw_${UUID.randomUUID()}",
            status = "PROCESSING",
        )
    }

    override suspend fun getTransactionHistory(
        userId: String,
        token: String
    ): TransactionHistoryResponse {
        return TransactionHistoryResponse(
            transactions = listOf(
                TransactionRecord(
                    id = "1",
                    type = "DEPOSIT",
                    amount = 10000.0,
                    currency = "NGN",
                    status = "SUCCESS",
                    createdAt = System.currentTimeMillis() - 86400000,
                ),
                TransactionRecord(
                    id = "2",
                    type = "WITHDRAWAL",
                    amount = 2000.0,
                    currency = "NGN",
                    status = "SUCCESS",
                    createdAt = System.currentTimeMillis() - 43200000,
                )
            )
        )
    }

    override suspend fun lockStakeAmount(
        request: LockStakeRequest,
        token: String
    ): LockStakeResponse {
        return LockStakeResponse(
            escrowId = "escrow_${UUID.randomUUID()}",
            status = "LOCKED",
        )
    }

    override suspend fun settleStake(
        request: SettleStakeRequest,
        token: String
    ): SettleStakeResponse {
        return SettleStakeResponse(
            status = "SETTLED",
            winnerPayout = 1800.0, // Assuming 1000 stake, 2000 pot, 10% fee
            adminFee = 200.0,
        )
    }

    override suspend fun joinMatchmakingQueue(
        request: MatchmakingRequest,
        token: String
    ): MatchmakingResponse {
        return MatchmakingResponse(
            queueId = "queue_${UUID.randomUUID()}",
            position = 1,
        )
    }

    override suspend fun getMatchmakingStatus(
        queueId: String,
        token: String
    ): MatchmakingStatusResponse {
        return MatchmakingStatusResponse(
            queueId = queueId,
            status = "MATCHED",
            opponentId = "opponent_456",
        )
    }

    override suspend fun submitGameResult(
        request: GameResultRequest,
        token: String
    ): GameResultResponse {
        return GameResultResponse(
            recorded = true,
            message = "Result recorded successfully",
        )
    }

    override suspend fun getLeaderboard(): LeaderboardResponse {
        return LeaderboardResponse(
            entries = listOf(
                LeaderboardEntry(1, "u1", "ProPlayer", 50, 5000, 0.75),
                LeaderboardEntry(2, "u2", "WhotMaster", 45, 4800, 0.70),
                LeaderboardEntry(3, "u3", "Arome", 40, 4200, 0.65),
            )
        )
    }
}
