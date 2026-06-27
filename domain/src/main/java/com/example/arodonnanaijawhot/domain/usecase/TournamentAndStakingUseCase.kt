package com.example.arodonnanaijawhot.domain.usecase

import com.example.arodonnanaijawhot.domain.model.Tournament
import com.example.arodonnanaijawhot.domain.model.StakingGame
import com.example.arodonnanaijawhot.gameengine.model.Player
import javax.inject.Inject

/**
 * Use case for managing tournament games.
 */
class ManageTournamentUseCase @Inject constructor() {

    /**
     * Creates a new tournament.
     */
    fun createTournament(
        tournamentId: String,
        name: String,
        players: List<Player>,
        roundsPerPlayer: Int = 3,
        entryFee: Double,
        currency: String,
    ): Tournament {
        require(players.size >= 4) { "Tournament requires at least 4 players" }
        require(roundsPerPlayer > 0) { "Rounds per player must be greater than 0" }

        return Tournament(
            id = tournamentId,
            name = name,
            players = players,
            roundsPerPlayer = roundsPerPlayer,
            entryFee = entryFee,
            currency = currency,
            currentRound = 0,
            isActive = true,
            roundScores = players.associate { it.id to 0 },
        )
    }

    /**
     * Progresses to the next round.
     */
    fun nextRound(tournament: Tournament): Tournament {
        val newRound = tournament.currentRound + 1
        val isComplete = newRound > tournament.roundsPerPlayer

        return tournament.copy(
            currentRound = newRound,
            isActive = !isComplete,
        )
    }

    /**
     * Updates scores after a round ends.
     */
    fun updateRoundScores(
        tournament: Tournament,
        roundScores: Map<String, Int>,
    ): Tournament {
        val updatedScores = tournament.roundScores.toMutableMap()

        roundScores.forEach { (playerId, score) ->
            updatedScores[playerId] = (updatedScores[playerId] ?: 0) + score
        }

        return tournament.copy(roundScores = updatedScores)
    }

    /**
     * Determines the tournament winner (lowest cumulative score).
     */
    fun determineTournamentWinner(tournament: Tournament): Player? {
        if (tournament.players.isEmpty()) return null

        return tournament.players.minByOrNull { player ->
            tournament.roundScores[player.id] ?: Int.MAX_VALUE
        }
    }

    /**
     * Calculates the prize distribution.
     */
    fun calculatePrizeDistribution(
        tournament: Tournament,
        totalPool: Double,
    ): Map<String, Double> {
        val adminFeePercentage = 0.10 // 10% admin fee
        val prizePool = totalPool * (1 - adminFeePercentage)

        val sortedPlayers = tournament.players.sortedBy { player ->
            tournament.roundScores[player.id] ?: Int.MAX_VALUE
        }

        val distribution = mutableMapOf<String, Double>()

        if (sortedPlayers.isNotEmpty()) {
            // 1st place: 60%, 2nd: 25%, 3rd: 15%
            distribution[sortedPlayers[0].id] = prizePool * 0.60

            if (sortedPlayers.size > 1) {
                distribution[sortedPlayers[1].id] = prizePool * 0.25
            }

            if (sortedPlayers.size > 2) {
                distribution[sortedPlayers[2].id] = prizePool * 0.15
            }
        }

        return distribution
    }
}

/**
 * Use case for managing staking games.
 */
class ManageStakingUseCase @Inject constructor() {

    /**
     * Creates a new staking game.
     */
    fun createStakingGame(
        gameId: String,
        player1Id: String,
        player2Id: String,
        stakeAmount: Double,
        currency: String,
    ): StakingGame {
        require(stakeAmount > 0) { "Stake amount must be greater than 0" }

        return StakingGame(
            id = gameId,
            player1Id = player1Id,
            player2Id = player2Id,
            stakeAmount = stakeAmount,
            currency = currency,
        )
    }

    /**
     * Settles the stake after game completion.
     * Winner gets 90% of the pot, 10% goes to admin.
     */
    fun settleStakingGame(
        game: StakingGame,
        winnerId: String,
    ): StakingGame {
        require(winnerId == game.player1Id || winnerId == game.player2Id) {
            "Winner must be one of the players"
        }

        val totalPot = game.stakeAmount * 2
        val adminFee = totalPot * 0.10
        val winnerPayout = totalPot * 0.90

        return game.copy(
            winnerId = winnerId,
            winnerPayout = winnerPayout,
            adminFee = adminFee,
        )
    }

    /**
     * Calculates the potential payout for a staking game.
     */
    fun calculatePotentialPayout(stakeAmount: Double): Double {
        val totalPot = stakeAmount * 2
        return totalPot * 0.90 // Winner gets 90%
    }
}
