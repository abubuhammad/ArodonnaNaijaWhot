package com.example.arodonnanaijawhot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.arodonnanaijawhot.presentation.navigation.Screen
import com.example.arodonnanaijawhot.presentation.screen.GameScreen
import com.example.arodonnanaijawhot.presentation.screen.SettingsScreen
import com.example.arodonnanaijawhot.presentation.screen.auth.AuthScreen
import com.example.arodonnanaijawhot.presentation.screen.menu.MainMenuScreen
import com.example.arodonnanaijawhot.presentation.screen.wallet.WalletScreen
import com.example.arodonnanaijawhot.presentation.screen.tournament.TournamentLobbyScreen
import com.example.arodonnanaijawhot.presentation.screen.staking.StakingGameScreen
import com.example.arodonnanaijawhot.presentation.viewmodel.AuthViewModel
import com.example.arodonnanaijawhot.presentation.viewmodel.AuthState
import com.example.arodonnanaijawhot.presentation.viewmodel.GameViewModel
import com.example.arodonnanaijawhot.presentation.viewmodel.TournamentViewModel
import com.example.arodonnanaijawhot.presentation.viewmodel.WalletViewModel
import com.example.arodonnanaijawhot.ui.theme.ArodonnaNaijaWhotTheme
import dagger.hilt.android.AndroidEntryPoint
import timber.log.Timber

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Timber.d("MainActivity created")

        setContent {
            ArodonnaNaijaWhotTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    val authViewModel: AuthViewModel = hiltViewModel()
                    val gameViewModel: GameViewModel = hiltViewModel()
                    val walletViewModel: WalletViewModel = hiltViewModel()
                    val tournamentViewModel: TournamentViewModel = hiltViewModel()

                    val authState by authViewModel.authStateFlow.collectAsState()

                    NavHost(
                        navController = navController,
                        startDestination = if (authState == AuthState.Authenticated) {
                            Screen.MainMenu.route
                        } else {
                            Screen.Auth.route
                        },
                    ) {
                        // Auth Screen
                        composable(Screen.Auth.route) {
                            AuthScreen(
                                viewModel = authViewModel,
                                onLoginSuccess = { token ->
                                    Timber.d("Login successful, navigating to main menu")
                                    // Initialize other ViewModels with the user token
                                    // For mock purposes, using "user_123"
                                    walletViewModel.initialize("user_123", token)
                                    navController.navigate(Screen.MainMenu.route) {
                                        popUpTo(Screen.Auth.route) { inclusive = true }
                                    }
                                },
                                onSignUpSuccess = { token ->
                                    Timber.d("Signup successful, navigating to main menu")
                                    walletViewModel.initialize("user_123", token)
                                    navController.navigate(Screen.MainMenu.route) {
                                        popUpTo(Screen.Auth.route) { inclusive = true }
                                    }
                                },
                            )
                        }

                        // Main Menu
                        composable(Screen.MainMenu.route) {
                            MainMenuScreen(
                                onCasualPlayClick = {
                                    Timber.d("Casual play clicked")
                                    gameViewModel.startCasualGame("Player")
                                    navController.navigate(Screen.Game.route)
                                },
                                onStakingClick = {
                                    Timber.d("Staking clicked")
                                    navController.navigate(Screen.StakingGame.route)
                                },
                                onTournamentClick = {
                                    Timber.d("Tournament clicked")
                                    navController.navigate(Screen.TournamentLobby.route)
                                },
                                onWalletClick = {
                                    Timber.d("Wallet clicked")
                                    navController.navigate(Screen.Wallet.route)
                                },
                                onSettingsClick = {
                                    Timber.d("Settings clicked")
                                    navController.navigate(Screen.Settings.route)
                                },
                            )
                        }

                        // Game Screen
                        composable(Screen.Game.route) {
                            GameScreen(viewModel = gameViewModel)
                        }

                        // Wallet Screen
                        composable(Screen.Wallet.route) {
                            WalletScreen(
                                ngnBalanceFlow = walletViewModel.ngnBalanceFlow,
                                usdtBalanceFlow = walletViewModel.usdtBalanceFlow,
                                transactionHistoryFlow = walletViewModel.transactionHistoryFlow,
                                onDepositClick = {
                                    Timber.d("Deposit clicked")
                                },
                                onWithdrawClick = {
                                    Timber.d("Withdraw clicked")
                                },
                            )
                        }

                        // Tournament Lobby
                        composable(Screen.TournamentLobby.route) {
                            TournamentLobbyScreen(
                                viewModel = tournamentViewModel,
                                onTournamentSelected = { tournament ->
                                    Timber.d("Tournament selected: ${tournament.name}")
                                    gameViewModel.startCasualGame("Player")
                                    navController.navigate(Screen.Game.route)
                                },
                                onNavigateBack = { navController.popBackStack() },
                            )
                        }

                        // Staking Game
                        composable(Screen.StakingGame.route) {
                            StakingGameScreen(
                                gameViewModel = gameViewModel,
                                walletViewModel = walletViewModel,
                                onGameStart = {
                                    Timber.d("Staking game started")
                                    navController.navigate(Screen.Game.route)
                                },
                                onNavigateBack = { navController.popBackStack() },
                            )
                        }

                        // Settings
                        composable(Screen.Settings.route) {
                            SettingsScreen(
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}