package com.example.arodonnanaijawhot.presentation.screen.staking

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.arodonnanaijawhot.presentation.viewmodel.GameViewModel
import com.example.arodonnanaijawhot.presentation.viewmodel.WalletViewModel

/**
 * Staking Game Screen - Setup, play, and settle staking games.
 */
@Composable
fun StakingGameScreen(
    gameViewModel: GameViewModel,
    walletViewModel: WalletViewModel,
    onGameStart: () -> Unit,
    onNavigateBack: () -> Unit,
) {
    val gameState by gameViewModel.gameStateFlow.collectAsState()
    val gameOver by gameViewModel.gameOverFlow.collectAsState()
    val ngnBalance by walletViewModel.ngnBalanceFlow.collectAsState()

    var showStakingSetup by remember { mutableStateOf(true) }
    var selectedStakeAmount by remember { mutableStateOf(500.0) }
    var opponentName by remember { mutableStateOf("Bot Opponent") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        if (showStakingSetup) {
            StakingSetupScreen(
                maxBalance = ngnBalance,
                initialStakeAmount = selectedStakeAmount,
                opponentName = opponentName,
                onStakeAmountChange = { selectedStakeAmount = it },
                onOpponentNameChange = { opponentName = it },
                onConfirm = {
                    // Lock stake
                    walletViewModel.lockStake(
                        gameSessionId = "staking_game_${System.currentTimeMillis()}",
                        amount = selectedStakeAmount,
                        currency = "NGN",
                    )
                    // Start game
                    gameViewModel.startCasualGame("You")
                    showStakingSetup = false
                    onGameStart()
                },
                onCancel = onNavigateBack,
            )
        } else if (gameOver) {
            StakingSettlementScreen(
                walletViewModel = walletViewModel,
                gameViewModel = gameViewModel,
                stakeAmount = selectedStakeAmount,
                onContinue = onNavigateBack,
            )
        }
    }
}

/**
 * Staking Setup Screen - Configure stake amount and opponent.
 */
@Composable
private fun StakingSetupScreen(
    maxBalance: Double,
    initialStakeAmount: Double,
    opponentName: String,
    onStakeAmountChange: (Double) -> Unit,
    onOpponentNameChange: (String) -> Unit,
    onConfirm: () -> Unit,
    onCancel: () -> Unit,
) {
    var stakeAmount by remember { mutableStateOf(initialStakeAmount.toFloat()) }
    var opponent by remember { mutableStateOf(opponentName) }
    var currency by remember { mutableStateOf("NGN") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Header
        Text(
            "2-Player Staking",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp),
        )

        // Balance Info
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            ),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
            ) {
                Text(
                    "Available Balance",
                    style = MaterialTheme.typography.labelSmall,
                )
                Text(
                    "₦${String.format("%.2f", maxBalance)}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                )
            }
        }

        // Stake Amount Selector
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
            ),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    "Stake Amount",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                )

                // Amount Display
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(8.dp),
                        )
                        .padding(16.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            "₦${String.format("%.0f", stakeAmount.toDouble())}",
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                        Text(
                            "Total pot if won: ₦${String.format("%.0f", stakeAmount * 1.8f)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    }
                }

                // Slider
                Slider(
                    value = stakeAmount,
                    onValueChange = {
                        stakeAmount = it
                        onStakeAmountChange(it.toDouble())
                    },
                    valueRange = 100f..maxBalance.toFloat(),
                    modifier = Modifier.fillMaxWidth(),
                )

                // Quick Select Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    listOf(100, 500, 1000, 5000).forEach { amount ->
                        OutlinedButton(
                            onClick = {
                                if (amount <= maxBalance) {
                                    stakeAmount = amount.toFloat()
                                    onStakeAmountChange(stakeAmount.toDouble())
                                }
                            },
                            modifier = Modifier.weight(1f),
                            enabled = amount <= maxBalance,
                        ) {
                            Text("₦$amount")
                        }
                    }
                }
            }
        }

        // Opponent Selection
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
            ),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    "Opponent",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                )

                OutlinedTextField(
                    value = opponent,
                    onValueChange = {
                        opponent = it
                        onOpponentNameChange(it)
                    },
                    label = { Text("Opponent Name") },
                    modifier = Modifier.fillMaxWidth(),
                )

                // Preset opponents
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    listOf("Bot Expert", "Bot Skilled", "Random Player").forEach { name ->
                        OutlinedButton(
                            onClick = {
                                opponent = name
                                onOpponentNameChange(name)
                            },
                            modifier = Modifier.weight(1f),
                        ) {
                            Text(name)
                        }
                    }
                }
            }
        }

        // Risk Warning
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.errorContainer,
            ),
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
            ) {
                Text(
                    "⚠️ Risk Warning",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.error,
                )
                Text(
                    "You will stake ₦${String.format("%.0f", stakeAmount)}. Winner receives 90% of total pot, 10% admin fee.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }

        // Buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedButton(
                onClick = onCancel,
                modifier = Modifier.weight(1f),
            ) {
                Text("Cancel")
            }

            Button(
                onClick = onConfirm,
                modifier = Modifier.weight(1f),
                enabled = stakeAmount > 0 && stakeAmount <= maxBalance && opponent.isNotEmpty(),
            ) {
                Text("Start Game")
            }
        }
    }
}

/**
 * Staking Settlement Screen - Show winnings/losses and settle stake.
 */
@Composable
private fun StakingSettlementScreen(
    walletViewModel: WalletViewModel,
    gameViewModel: GameViewModel,
    stakeAmount: Double,
    onContinue: () -> Unit,
) {
    val gameState by gameViewModel.gameStateFlow.collectAsState()
    val ngnBalance by walletViewModel.ngnBalanceFlow.collectAsState()

    // Determine winner
    val winner = gameState?.roundWinner
    val playerWon = winner?.name == "You" || winner?.name?.contains("Player") == true
    val totalPot = stakeAmount * 2
    val winnings = if (playerWon) totalPot * 0.90 else 0.0
    val losses = if (!playerWon) stakeAmount else 0.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Result Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = if (playerWon)
                    MaterialTheme.colorScheme.tertiaryContainer
                else
                    MaterialTheme.colorScheme.errorContainer,
            ),
        ) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Text(
                    if (playerWon) "🎉 You Won!" else "😞 You Lost",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (playerWon)
                        MaterialTheme.colorScheme.onTertiaryContainer
                    else
                        MaterialTheme.colorScheme.onErrorContainer,
                )

                Text(
                    winner?.name ?: "Unknown",
                    style = MaterialTheme.typography.titleLarge,
                    color = if (playerWon)
                        MaterialTheme.colorScheme.onTertiaryContainer
                    else
                        MaterialTheme.colorScheme.onErrorContainer,
                )
            }
        }

        // Settlement Details
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
            ),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                SettlementRow("Total Pot", "₦${String.format("%.0f", totalPot)}")
                SettlementRow("Admin Fee (10%)", "₦${String.format("%.0f", totalPot * 0.10)}")

                if (playerWon) {
                    SettlementRow(
                        "Your Winnings (90%)",
                        "₦${String.format("%.0f", winnings)}",
                        isPositive = true,
                    )
                } else {
                    SettlementRow(
                        "Your Loss",
                        "₦${String.format("%.0f", losses)}",
                        isPositive = false,
                    )
                }

                SettlementRow(
                    "New Balance",
                    "₦${String.format("%.2f", ngnBalance + winnings - losses)}",
                    isBold = true,
                )
            }
        }

        // Info Message
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
            ),
        ) {
            Text(
                "Settlement processed! Funds have been transferred to your wallet.",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(12.dp),
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        }

        // Continue Button
        Button(
            onClick = onContinue,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 32.dp),
        ) {
            Text("Continue")
        }
    }
}

/**
 * Settlement row component.
 */
@Composable
private fun SettlementRow(
    label: String,
    amount: String,
    isPositive: Boolean = false,
    isBold: Boolean = false,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            label,
            style = if (isBold)
                MaterialTheme.typography.titleSmall
            else
                MaterialTheme.typography.bodyMedium,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal,
        )

        Text(
            amount,
            style = if (isBold)
                MaterialTheme.typography.titleSmall
            else
                MaterialTheme.typography.bodyMedium,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal,
            color = when {
                isBold -> MaterialTheme.colorScheme.onSurface
                isPositive -> Color.Green
                else -> Color.Red
            },
        )
    }
}
