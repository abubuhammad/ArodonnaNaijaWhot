package com.example.arodonnanaijawhot.gameengine.model

/**
 * Calculates and manages scores in Nigerian Whot.
 *
 * Scoring Rules:
 * - When a round ends (one player empties their hand), all other players sum their remaining card values.
 * - Star cards count their inner value (number × 2).
 * - Whot-20 cards count as 20 points.
 * - Other cards count as their number.
 * - Cumulative format: Lower total scores win (Tournament mode).
 * - Streak format: Wins accumulate (2-Player Staking).
 */
class Scoring {
    private val playerScores = mutableMapOf<String, Int>()
    private val roundScores = mutableListOf<Map<String, Int>>()

    /**
     * Initializes scores for all players.
     */
    fun initializeScores(players: List<Player>) {
        players.forEach { player ->
            playerScores[player.id] = 0
        }
    }

    /**
     * Records the scores for the current round.
     * @param players List of all players (excluding the winner who played their last card).
     * @return Map of playerId to their round score.
     */
    fun recordRoundScores(players: List<Player>): Map<String, Int> {
        val roundScoreMap = mutableMapOf<String, Int>()

        players.forEach { player ->
            val score = GameRules.calculateScore(player.hand)
            roundScoreMap[player.id] = score
            playerScores[player.id] = (playerScores[player.id] ?: 0) + score
        }

        roundScores.add(roundScoreMap)
        return roundScoreMap
    }

    /**
     * Gets the cumulative score for a player (used in Tournament mode).
     */
    fun getCumulativeScore(playerId: String): Int = playerScores[playerId] ?: 0

    /**
     * Gets all cumulative scores.
     */
    fun getAllCumulativeScores(): Map<String, Int> = playerScores.toMap()

    /**
     * Determines the winner based on cumulative scores (lowest score wins in Tournament).
     */
    fun getWinnerByLowestScore(players: List<Player>): Player? {
        if (players.isEmpty()) return null

        var winner = players[0]
        var lowestScore = playerScores[winner.id] ?: Int.MAX_VALUE

        players.forEach { player ->
            val score = playerScores[player.id] ?: Int.MAX_VALUE
            if (score < lowestScore) {
                lowestScore = score
                winner = player
            }
        }

        return winner
    }

    /**
     * Gets the history of all rounds' scores.
     */
    fun getRoundHistory(): List<Map<String, Int>> = roundScores.toList()

    /**
     * Resets all scores (for a new tournament or series).
     */
    fun reset() {
        playerScores.clear()
        roundScores.clear()
    }

    /**
     * Resets only the round scores but keeps cumulative scores (for next round in a series).
     */
    fun resetRoundScores() {
        roundScores.clear()
    }

    /**
     * Gets the score for a specific round.
     */
    fun getRoundScore(roundIndex: Int): Map<String, Int>? =
        if (roundIndex in roundScores.indices) roundScores[roundIndex] else null

    /**
     * Gets the number of rounds played.
     */
    fun getRoundCount(): Int = roundScores.size
}
