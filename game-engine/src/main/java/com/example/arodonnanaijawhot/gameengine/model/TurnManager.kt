package com.example.arodonnanaijawhot.gameengine.model

/**
 * Manages the turn order and game flow in Nigerian Whot.
 *
 * Handles:
 * - Turn rotation (clockwise/counter-clockwise)
 * - Skipping players
 * - Player suspension
 * - Restarting turns
 */
class TurnManager(
    private val players: List<Player>,
    private var currentPlayerIndex: Int = 0,
) {
    private var direction = 1 // 1 for clockwise, -1 for counter-clockwise
    private val suspendedPlayers = mutableSetOf<String>()

    /**
     * Gets the current active player.
     */
    fun getCurrentPlayer(): Player = players[currentPlayerIndex]

    /**
     * Gets the next player without advancing the turn.
     */
    fun getNextPlayer(): Player {
        var nextIndex = (currentPlayerIndex + direction) % players.size
        if (nextIndex < 0) nextIndex += players.size

        // Skip inactive players
        var attempts = 0
        while (!players[nextIndex].isActive && attempts < players.size) {
            nextIndex = (nextIndex + direction) % players.size
            if (nextIndex < 0) nextIndex += players.size
            attempts++
        }

        return players[nextIndex]
    }

    /**
     * Advances to the next player's turn.
     */
    fun nextTurn() {
        do {
            currentPlayerIndex = (currentPlayerIndex + direction) % players.size
            if (currentPlayerIndex < 0) currentPlayerIndex += players.size
        } while (!players[currentPlayerIndex].isActive)
    }

    /**
     * Skips the next player's turn.
     */
    fun skipNextPlayer() {
        nextTurn()
    }

    /**
     * Suspends the next player for one turn.
     */
    fun suspendNextPlayer() {
        val nextPlayer = getNextPlayer()
        suspendedPlayers.add(nextPlayer.id)
    }

    /**
     * Restarts the current player's turn (for Hold On and General Market effects).
     */
    fun restartCurrentTurn() {
        // Current player remains the same; no action needed
    }

    /**
     * Reverses the direction of play (clockwise to counter-clockwise or vice versa).
     * (Currently not used in standard Nigerian Whot, but kept for extensibility.)
     */
    fun reverseDirection() {
        direction *= -1
    }

    /**
     * Checks if a player is suspended.
     */
    fun isPlayerSuspended(playerId: String): Boolean = playerId in suspendedPlayers

    /**
     * Removes a player's suspension status (called at the start of their turn).
     */
    fun removeSuspension(playerId: String) {
        suspendedPlayers.remove(playerId)
    }

    /**
     * Gets the current turn index (for logging or state tracking).
     */
    fun getCurrentPlayerIndex(): Int = currentPlayerIndex

    /**
     * Deactivates a player (removes them from the game).
     */
    fun deactivatePlayer(playerId: String) {
        players.find { it.id == playerId }?.isActive = false
    }

    /**
     * Resets all suspensions and directions for a new round.
     */
    fun reset() {
        suspendedPlayers.clear()
        direction = 1
        currentPlayerIndex = 0
    }

    /**
     * Gets all active players.
     */
    fun getActivePlayers(): List<Player> = players.filter { it.isActive }

    /**
     * Returns the number of active players remaining.
     */
    fun activePlayerCount(): Int = players.count { it.isActive }
}
