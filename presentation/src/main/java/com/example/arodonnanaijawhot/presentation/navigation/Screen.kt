package com.example.arodonnanaijawhot.presentation.navigation

/**
 * Sealed class for navigation routes in the app.
 */
sealed class Screen(val route: String) {
    object Auth : Screen("auth")
    object MainMenu : Screen("main_menu")
    object Game : Screen("game")
    object Wallet : Screen("wallet")
    object Settings : Screen("settings")
    object GameMode : Screen("game_mode")
    object TournamentLobby : Screen("tournament_lobby")
    object StakingGame : Screen("staking_game")
}

/**
 * Navigation events that can be triggered from ViewModels.
 */
sealed class NavigationEvent {
    data class NavigateTo(val screen: Screen) : NavigationEvent()
    object NavigateBack : NavigationEvent()
    data class NavigateWithArg(val screen: Screen, val args: Map<String, Any>) : NavigationEvent()
}
