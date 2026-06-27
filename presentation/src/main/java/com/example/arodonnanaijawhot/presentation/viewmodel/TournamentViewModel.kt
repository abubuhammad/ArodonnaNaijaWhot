package com.example.arodonnanaijawhot.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.arodonnanaijawhot.domain.model.Tournament
import com.example.arodonnanaijawhot.domain.usecase.ManageTournamentUseCase
import com.example.arodonnanaijawhot.gameengine.model.Player
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import java.util.UUID
import javax.inject.Inject

/**
 * ViewModel for managing tournament games.
 */
@HiltViewModel
class TournamentViewModel @Inject constructor(
    private val manageTournamentUseCase: ManageTournamentUseCase,
) : ViewModel() {

    private val _tournamentFlow = MutableStateFlow<Tournament?>(null)
    val tournamentFlow: StateFlow<Tournament?> = _tournamentFlow.asStateFlow()

    private val _tournamentListFlow = MutableStateFlow<List<Tournament>>(emptyList())
    val tournamentListFlow: StateFlow<List<Tournament>> = _tournamentListFlow.asStateFlow()

    private val _loadingFlow = MutableStateFlow(false)
    val loadingFlow: StateFlow<Boolean> = _loadingFlow.asStateFlow()

    private val _errorMessageFlow = MutableStateFlow("")
    val errorMessageFlow: StateFlow<String> = _errorMessageFlow.asStateFlow()

    private val _tournamentWinnerFlow = MutableStateFlow<Player?>(null)
    val tournamentWinnerFlow: StateFlow<Player?> = _tournamentWinnerFlow.asStateFlow()

    /**
     * Creates a new tournament.
     */
    fun createTournament(
        name: String,
        playerNames: List<String>,
        roundsPerPlayer: Int = 3,
        entryFee: Double = 1000.0,
        currency: String = "NGN",
    ) {
        if (playerNames.size < 4) {
            _errorMessageFlow.value = "Tournament requires at least 4 players"
            return
        }

        viewModelScope.launch {
            _loadingFlow.value = true
            _errorMessageFlow.value = ""

            try {
                val players = playerNames.mapIndexed { index, name ->
                    Player(
                        id = "player_${index + 1}",
                        name = name,
                        isAI = index > 0, // First player is human, rest AI
                    )
                }

                val tournament = manageTournamentUseCase.createTournament(
                    tournamentId = UUID.randomUUID().toString(),
                    name = name,
                    players = players,
                    roundsPerPlayer = roundsPerPlayer,
                    entryFee = entryFee,
                    currency = currency,
                )

                _tournamentFlow.value = tournament
                _tournamentListFlow.value = listOf(tournament)
                Timber.d("Tournament created: ${tournament.name}")
            } catch (e: Exception) {
                _errorMessageFlow.value = e.message ?: "Failed to create tournament"
                Timber.e(e, "Failed to create tournament")
            }

            _loadingFlow.value = false
        }
    }

    /**
     * Joins an existing tournament.
     */
    fun joinTournament(tournamentId: String, playerName: String) {
        viewModelScope.launch {
            try {
                val tournament = _tournamentListFlow.value.find { it.id == tournamentId }
                if (tournament != null) {
                    _tournamentFlow.value = tournament
                    Timber.d("Joined tournament: ${tournament.name}")
                } else {
                    _errorMessageFlow.value = "Tournament not found"
                }
            } catch (e: Exception) {
                _errorMessageFlow.value = e.message ?: "Failed to join tournament"
                Timber.e(e, "Failed to join tournament")
            }
        }
    }

    /**
     * Progresses to the next round.
     */
    fun nextRound() {
        val currentTournament = _tournamentFlow.value ?: return

        viewModelScope.launch {
            try {
                val updated = manageTournamentUseCase.nextRound(currentTournament)
                _tournamentFlow.value = updated

                if (!updated.isActive) {
                    determineWinner(updated)
                }

                Timber.d("Tournament progressed to round ${updated.currentRound}")
            } catch (e: Exception) {
                _errorMessageFlow.value = e.message ?: "Failed to progress round"
                Timber.e(e, "Failed to progress round")
            }
        }
    }

    /**
     * Updates round scores after a game ends.
     */
    fun updateRoundScores(roundScores: Map<String, Int>) {
        val currentTournament = _tournamentFlow.value ?: return

        viewModelScope.launch {
            try {
                val updated = manageTournamentUseCase.updateRoundScores(
                    currentTournament,
                    roundScores,
                )
                _tournamentFlow.value = updated
                Timber.d("Round scores updated: $roundScores")
            } catch (e: Exception) {
                _errorMessageFlow.value = e.message ?: "Failed to update scores"
                Timber.e(e, "Failed to update scores")
            }
        }
    }

    /**
     * Determines the tournament winner.
     */
    private fun determineWinner(tournament: Tournament) {
        val winner = manageTournamentUseCase.determineTournamentWinner(tournament)
        _tournamentWinnerFlow.value = winner
        Timber.d("Tournament winner: ${winner?.name}")
    }

    /**
     * Gets prize distribution for the tournament.
     */
    fun getPrizeDistribution(): Map<String, Double> {
        val tournament = _tournamentFlow.value ?: return emptyMap()
        val totalPool = tournament.entryFee * tournament.players.size
        return manageTournamentUseCase.calculatePrizeDistribution(tournament, totalPool)
    }

    /**
     * Fetches available tournaments (mock implementation).
     */
    fun fetchTournaments() {
        viewModelScope.launch {
            _loadingFlow.value = true
            // Mock data - replace with API call
            val mockTournaments = listOf(
                manageTournamentUseCase.createTournament(
                    tournamentId = "tourn_1",
                    name = "Championship League",
                    players = listOf(
                        Player("p1", "You", isAI = false),
                        Player("p2", "Bot 1", isAI = true),
                        Player("p3", "Bot 2", isAI = true),
                        Player("p4", "Bot 3", isAI = true),
                    ),
                    roundsPerPlayer = 3,
                    entryFee = 2000.0,
                    currency = "NGN",
                ),
            )
            _tournamentListFlow.value = mockTournaments
            _loadingFlow.value = false
        }
    }

    /**
     * Clears current tournament.
     */
    fun clearTournament() {
        _tournamentFlow.value = null
        _tournamentWinnerFlow.value = null
    }
}
