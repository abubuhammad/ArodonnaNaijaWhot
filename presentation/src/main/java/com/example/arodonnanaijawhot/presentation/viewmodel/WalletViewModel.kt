package com.example.arodonnanaijawhot.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.arodonnanaijawhot.core.util.Result
import com.example.arodonnanaijawhot.data.repository.WalletRepository
import com.example.arodonnanaijawhot.data.repository.StakingRepository
import com.example.arodonnanaijawhot.presentation.screen.wallet.TransactionItemUI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import timber.log.Timber
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

/**
 * ViewModel for wallet operations and balance management.
 */
@HiltViewModel
class WalletViewModel @Inject constructor(
    private val walletRepository: WalletRepository,
    private val stakingRepository: StakingRepository,
) : ViewModel() {

    private var currentUserId = ""
    private var currentToken = ""

    // Balance states
    private val _ngnBalanceFlow = MutableStateFlow(0.0)
    val ngnBalanceFlow: StateFlow<Double> = _ngnBalanceFlow.asStateFlow()

    private val _usdtBalanceFlow = MutableStateFlow(0.0)
    val usdtBalanceFlow: StateFlow<Double> = _usdtBalanceFlow.asStateFlow()

    private val _transactionHistoryFlow = MutableStateFlow<List<TransactionItemUI>>(emptyList())
    val transactionHistoryFlow: StateFlow<List<TransactionItemUI>> = _transactionHistoryFlow.asStateFlow()

    private val _loadingFlow = MutableStateFlow(false)
    val loadingFlow: StateFlow<Boolean> = _loadingFlow.asStateFlow()

    private val _errorMessageFlow = MutableStateFlow("")
    val errorMessageFlow: StateFlow<String> = _errorMessageFlow.asStateFlow()

    /**
     * Initializes the wallet ViewModel with user ID and token.
     */
    fun initialize(userId: String, token: String) {
        this.currentUserId = userId
        this.currentToken = token
        refreshWallet()
        fetchTransactionHistory()
    }

    /**
     * Refreshes wallet balance from the server.
     */
    fun refreshWallet() {
        viewModelScope.launch {
            _loadingFlow.value = true
            _errorMessageFlow.value = ""

            when (val result = walletRepository.refreshWallet(currentUserId, currentToken)) {
                is Result.Success -> {
                    _ngnBalanceFlow.value = result.data.ngnBalance
                    _usdtBalanceFlow.value = result.data.usdtBalance
                    Timber.d("Wallet refreshed: NGN=${result.data.ngnBalance}, USDT=${result.data.usdtBalance}")
                }

                is Result.Error -> {
                    _errorMessageFlow.value = result.exception.message ?: "Failed to refresh wallet"
                    Timber.e(result.exception, "Failed to refresh wallet")
                }

                is Result.Loading -> {}
            }

            _loadingFlow.value = false
        }
    }

    /**
     * Fetches transaction history.
     */
    private fun fetchTransactionHistory() {
        viewModelScope.launch {
            when (val result = walletRepository.getTransactionHistory(currentUserId, currentToken)) {
                is Result.Success -> {
                    val items = result.data.map { entity ->
                        val dateFormat = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
                        val dateString = dateFormat.format(Date(entity.createdAt))

                        TransactionItemUI(
                            type = entity.type,
                            amount = entity.amount,
                            currency = entity.currency,
                            date = dateString,
                            status = entity.status,
                        )
                    }
                    _transactionHistoryFlow.value = items
                    Timber.d("Fetched ${items.size} transactions")
                }

                is Result.Error -> {
                    _errorMessageFlow.value = result.exception.message ?: "Failed to fetch transactions"
                    Timber.e(result.exception, "Failed to fetch transactions")
                }

                is Result.Loading -> {}
            }
        }
    }

    /**
     * Initiates a fiat deposit.
     */
    fun depositFiat(amount: Double, currency: String, paymentMethod: String) {
        viewModelScope.launch {
            _loadingFlow.value = true
            _errorMessageFlow.value = ""

            when (val result = walletRepository.initiateFiatDeposit(
                currentUserId,
                amount,
                currency,
                paymentMethod,
                currentToken,
            )) {
                is Result.Success -> {
                    _errorMessageFlow.value = "Deposit initiated: ${result.data}"
                    refreshWallet()
                    Timber.d("Deposit initiated: ${result.data}")
                }

                is Result.Error -> {
                    _errorMessageFlow.value = result.exception.message ?: "Deposit failed"
                    Timber.e(result.exception, "Deposit failed")
                }

                is Result.Loading -> {}
            }

            _loadingFlow.value = false
        }
    }

    /**
     * Gets crypto deposit address.
     */
    fun getCryptoDepositAddress(cryptocurrency: String, onAddressGenerated: (String) -> Unit) {
        viewModelScope.launch {
            _loadingFlow.value = true

            when (val result = walletRepository.getCryptoDepositAddress(
                currentUserId,
                cryptocurrency,
                currentToken,
            )) {
                is Result.Success -> {
                    onAddressGenerated(result.data)
                    Timber.d("Generated address for $cryptocurrency")
                }

                is Result.Error -> {
                    _errorMessageFlow.value = result.exception.message ?: "Failed to get address"
                    Timber.e(result.exception, "Failed to get crypto address")
                }

                is Result.Loading -> {}
            }

            _loadingFlow.value = false
        }
    }

    /**
     * Initiates a withdrawal.
     */
    fun withdraw(amount: Double, currency: String, destinationAddress: String) {
        viewModelScope.launch {
            _loadingFlow.value = true
            _errorMessageFlow.value = ""

            when (val result = walletRepository.initiateWithdrawal(
                currentUserId,
                amount,
                currency,
                destinationAddress,
                currentToken,
            )) {
                is Result.Success -> {
                    _errorMessageFlow.value = "Withdrawal initiated: ${result.data}"
                    refreshWallet()
                    Timber.d("Withdrawal initiated: ${result.data}")
                }

                is Result.Error -> {
                    _errorMessageFlow.value = result.exception.message ?: "Withdrawal failed"
                    Timber.e(result.exception, "Withdrawal failed")
                }

                is Result.Loading -> {}
            }

            _loadingFlow.value = false
        }
    }

    /**
     * Locks stake amount in escrow for a game.
     */
    fun lockStake(gameSessionId: String, amount: Double, currency: String) {
        viewModelScope.launch {
            when (val result = stakingRepository.lockStake(
                gameSessionId,
                amount,
                currency,
                currentToken,
            )) {
                is Result.Success -> {
                    Timber.d("Stake locked: ${result.data}")
                }

                is Result.Error -> {
                    _errorMessageFlow.value = result.exception.message ?: "Failed to lock stake"
                    Timber.e(result.exception, "Failed to lock stake")
                }

                is Result.Loading -> {}
            }
        }
    }

    /**
     * Settles stake after game completion.
     */
    fun settleStake(
        escrowId: String,
        winnerId: String,
        loserIds: List<String>,
        proof: String,
        onSettlementComplete: (Double) -> Unit,
    ) {
        viewModelScope.launch {
            when (val result = stakingRepository.settleStake(
                escrowId,
                winnerId,
                loserIds,
                proof,
                currentToken,
            )) {
                is Result.Success -> {
                    onSettlementComplete(result.data)
                    refreshWallet()
                    Timber.d("Stake settled, payout: ${result.data}")
                }

                is Result.Error -> {
                    _errorMessageFlow.value = result.exception.message ?: "Failed to settle stake"
                    Timber.e(result.exception, "Failed to settle stake")
                }

                is Result.Loading -> {}
            }
        }
    }
}
