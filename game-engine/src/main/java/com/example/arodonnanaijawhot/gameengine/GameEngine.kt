package com.example.arodonnanaijawhot.gameengine

import com.example.arodonnanaijawhot.gameengine.ai.WhotAI
import com.example.arodonnanaijawhot.gameengine.model.Card
import com.example.arodonnanaijawhot.gameengine.model.CardSuit
import com.example.arodonnanaijawhot.gameengine.model.Deck
import com.example.arodonnanaijawhot.gameengine.model.GameRules
import com.example.arodonnanaijawhot.gameengine.model.Player
import com.example.arodonnanaijawhot.gameengine.model.Scoring
import com.example.arodonnanaijawhot.gameengine.model.SpecialCardEffect
import com.example.arodonnanaijawhot.gameengine.model.TurnManager
import timber.log.Timber
import kotlin.random.Random

/**
 * Main game engine for Nigerian Whot.
 *
 * Responsibilities:
 * - Manages the game state (players, deck, pile, current player).
 * - Validates and executes player moves.
 * - Enforces all Nigerian Whot rules.
 * - Handles special card effects (Draw, Hold On, Suspension, etc.).
 * - Manages market recycling when deck depletes.
 * - Tracks scores and determines winners.
 */
class GameEngine(
    private val players: List<Player>,
    private val initialHandSize: Int = 5, // Can be 5, 6, or 7
    private val random: Random = Random.Default,
) {
    private val deck = Deck(random)
    private val pile = mutableListOf<Card>() // Cards played on the table
    private val market = mutableListOf<Card>() // Cards in the market (for recycling)
    private val turnManager = TurnManager(players)
    private val scoring = Scoring()
    private val ai = WhotAI(random)

    // Game state tracking
    private var demandedSuit: CardSuit? = null // Set when Whot-20 is played
    private var gameActive = false
    private var roundWinner: Player? = null
    private var lastPlayedCard: Card? = null
    private var pendingDrawCount = 0 // For cascading Draw cards (2 or 5)
    private var pendingDrawCardNumber = 0 // Which card number triggered the draw

    /**
     * Initializes a new game:
     * - Deals initial hand to all players.
     * - Draws the first call card.
     * - Sets the game as active.
     */
    fun startGame() {
        Timber.d("Starting new game with ${players.size} players, hand size $initialHandSize")

        scoring.initializeScores(players)

        // Deal cards to all players
        players.forEach { player ->
            val hand = deck.drawMultiple(initialHandSize)
            player.addCards(hand)
            Timber.d("${player.name} received $initialHandSize cards")
        }

        // Draw the first call card (market opener)
        val firstCard = deck.draw()
        requireNotNull(firstCard) { "Deck must have cards for the first card" }
        pile.add(firstCard)
        lastPlayedCard = firstCard

        Timber.d("First call card: $firstCard")

        gameActive = true
        turnManager.reset()
    }

    /**
     * Validates and executes a player's move (playing a card).
     * @param playerId The ID of the player making the move.
     * @param card The card to play.
     * @param demandedSuitForWhot Optional suit to demand if playing Whot-20.
     * @return Result of the move (success or error reason).
     */
    fun playCard(
        playerId: String,
        card: Card,
        demandedSuitForWhot: CardSuit? = null,
    ): PlayResult {
        if (!gameActive) return PlayResult.GameNotActive

        val currentPlayer = turnManager.getCurrentPlayer()
        if (currentPlayer.id != playerId) {
            return PlayResult.NotYourTurn
        }

        // Check if there's a pending draw to handle first
        if (pendingDrawCount > 0) {
            if (!GameRules.isValidDefense(card, pendingDrawCardNumber)) {
                return PlayResult.InvalidDefense
            }
        }

        // Validate the play against the current call card
        val callCard = pile.last()
        if (!GameRules.canPlayCard(card, callCard, demandedSuit)) {
            return PlayResult.InvalidPlay
        }

        // Remove card from player's hand
        if (!currentPlayer.removeCard(card)) {
            return PlayResult.CardNotInHand
        }

        // Add card to pile
        pile.add(card)
        lastPlayedCard = card

        Timber.d("${currentPlayer.name} played $card (hand size now: ${currentPlayer.handSize()})")

        // Check for win condition
        if (currentPlayer.hasWon()) {
            gameActive = false
            roundWinner = currentPlayer
            Timber.d("${currentPlayer.name} has won the round!")
            return PlayResult.RoundWon
        }

        // Handle special card effects
        val effect = GameRules.getCardEffect(card)
        return handleCardEffect(effect, demandedSuitForWhot)
    }

    /**
     * Handles the execution of special card effects.
     */
    private fun handleCardEffect(effect: SpecialCardEffect, demandedSuitForWhot: CardSuit?): PlayResult {
        return when (effect) {
            SpecialCardEffect.HoldOn -> {
                // Player plays again; next player is skipped
                turnManager.skipNextPlayer()
                Timber.d("Hold On! Current player plays again, next player skipped.")
                PlayResult.HoldOnPlayed
            }

            SpecialCardEffect.PickTwo -> {
                pendingDrawCount = 2
                pendingDrawCardNumber = 2
                Timber.d("Pick Two! Next player must draw 2 or play another 2.")
                PlayResult.PickTwoPlayed
            }

            SpecialCardEffect.PickThree -> {
                pendingDrawCount = 3
                pendingDrawCardNumber = 5
                Timber.d("Pick Three! Next player must draw 3 or play a 5.")
                PlayResult.PickThreePlayedd
            }

            SpecialCardEffect.Suspension -> {
                turnManager.suspendNextPlayer()
                turnManager.nextTurn()
                Timber.d("Suspension! Next player is suspended.")
                PlayResult.SuspensionPlayed
            }

            SpecialCardEffect.GeneralMarket -> {
                // All other players draw 1, then this player plays again
                val currentPlayer = turnManager.getCurrentPlayer()
                players.forEach { player ->
                    if (player.id != currentPlayer.id && player.isActive) {
                        val card = drawCard()
                        player.addCard(card)
                        Timber.d("${player.name} drew 1 card (General Market)")
                    }
                }
                turnManager.restartCurrentTurn()
                Timber.d("General Market! All others drew 1 card; ${currentPlayer.name} plays again.")
                PlayResult.GeneralMarketPlayed
            }

            SpecialCardEffect.Whot -> {
                val suit = demandedSuitForWhot ?: return PlayResult.InvalidPlay
                this.demandedSuit = suit
                turnManager.nextTurn()
                Timber.d("Whot-20! Demanded suit: ${suit.displayName}")
                PlayResult.WhotPlayed
            }

            SpecialCardEffect.None -> {
                if (pendingDrawCount > 0) {
                    // Cascading defense: player played a defense card
                    Timber.d("Cascading defense! Pending draw reset.")
                    pendingDrawCount = 0
                    pendingDrawCardNumber = 0
                } else {
                    turnManager.nextTurn()
                }
                demandedSuit = null
                PlayResult.CardPlayed
            }
        }
    }

    /**
     * Forces a player to draw cards when they have no valid play.
     * @param playerId The ID of the player drawing.
     * @return Result of the draw action.
     */
    fun drawFromMarket(playerId: String): DrawResult {
        if (!gameActive) return DrawResult.GameNotActive

        val currentPlayer = turnManager.getCurrentPlayer()
        if (currentPlayer.id != playerId) {
            return DrawResult.NotYourTurn
        }

        // Handle pending draws (2 or 5 cards)
        if (pendingDrawCount > 0) {
            Timber.d("${currentPlayer.name} couldn't defend. Drawing $pendingDrawCount cards.")
            repeat(pendingDrawCount) {
                val card = drawCard()
                currentPlayer.addCard(card)
            }
            pendingDrawCount = 0
            pendingDrawCardNumber = 0
            turnManager.nextTurn()
            demandedSuit = null
            return DrawResult.DrawCompleted
        }

        // Normal market draw (no valid play)
        val card = drawCard()
        currentPlayer.addCard(card)
        Timber.d("${currentPlayer.name} drew 1 card from market")

        // If still no valid play, turn passes to next player
        val callCard = pile.last()
        val validPlays = currentPlayer.getValidPlays(callCard, demandedSuit)
        if (validPlays.isEmpty()) {
            Timber.d("${currentPlayer.name} still has no valid play. Turn passes.")
            turnManager.nextTurn()
            return DrawResult.NoValidPlayAfterDraw
        }

        return DrawResult.DrawCompleted
    }

    /**
     * Draws a single card from the market, recycling the pile if necessary.
     * @return A single card.
     */
    private fun drawCard(): Card {
        return if (deck.isEmpty()) {
            // Recycle all cards under the call card
            recyclePile()
            deck.draw() ?: throw IllegalStateException("No cards available after recycle")
        } else {
            deck.draw() ?: throw IllegalStateException("No cards available to draw")
        }
    }

    /**
     * Recycles all cards under the call card when the market empties.
     * The top card (call card) remains as the base.
     */
    private fun recyclePile() {
        Timber.d("Recycling pile! ${pile.size - 1} cards returned to market.")

        // Keep the top card (call card), recycle all others
        val callCard = pile.removeLast()
        deck.addCards(pile)
        pile.clear()
        deck.shuffle()
        // Re-add the call card to the top
        pile.add(callCard)
    }

    /**
     * Ends the round and calculates final scores.
     * @return The round summary (winner and all player scores).
     */
    fun endRound(): RoundSummary {
        if (roundWinner == null) {
            throw IllegalStateException("No round winner set; round not complete")
        }

        // Calculate scores for all remaining players
        val remainingPlayers = players.filter { it.isActive && it.id != roundWinner!!.id }
        val roundScores = scoring.recordRoundScores(remainingPlayers)

        Timber.d("Round ended. Winner: ${roundWinner!!.name}")
        Timber.d("Round scores: $roundScores")

        return RoundSummary(
            roundWinner = roundWinner!!,
            roundScores = roundScores,
            cumulativeScores = scoring.getAllCumulativeScores(),
        )
    }

    /**
     * Gets the current game state for UI rendering.
     */
    fun getGameState(): GameState {
        return GameState(
            currentPlayer = turnManager.getCurrentPlayer(),
            players = players.toList(),
            callCard = pile.lastOrNull(),
            playerHandSizes = players.associate { it.id to it.handSize() },
            deckRemaining = deck.remainingCount(),
            demandedSuit = demandedSuit,
            gameActive = gameActive,
            roundWinner = roundWinner,
            pendingDrawCount = pendingDrawCount,
        )
    }

    /**
     * Gets valid plays for the current player.
     */
    fun getValidPlaysForCurrent(): List<Card> {
        val currentPlayer = turnManager.getCurrentPlayer()
        val callCard = pile.lastOrNull() ?: return emptyList()
        return currentPlayer.getValidPlays(callCard, demandedSuit)
    }

    /**
     * AI makes its move (for AI opponents).
     */
    fun aiMakeMove(): PlayResult {
        val currentPlayer = turnManager.getCurrentPlayer()
        if (!currentPlayer.isAI || !gameActive) {
            return PlayResult.NotAITurn
        }

        val callCard = pile.lastOrNull() ?: return PlayResult.InvalidPlay
        val validPlays = currentPlayer.getValidPlays(callCard, demandedSuit)

        return if (validPlays.isEmpty()) {
            Timber.d("${currentPlayer.name} (AI) has no valid play; drawing.")
            val drawResult = drawFromMarket(currentPlayer.id)
            if (drawResult == DrawResult.DrawCompleted) {
                PlayResult.AIDrawn
            } else {
                PlayResult.AIDrawn // Still return AIDrawn for consistency
            }
        } else {
            val cardToPlay = ai.selectCardToPlay(currentPlayer.hand, callCard, demandedSuit)
                ?: return PlayResult.InvalidPlay

            val demandedSuitForWhot = if (cardToPlay.isWhotCard) {
                ai.selectDemandedSuit(currentPlayer.hand)
            } else {
                null
            }

            Timber.d("${currentPlayer.name} (AI) plays $cardToPlay")
            playCard(currentPlayer.id, cardToPlay, demandedSuitForWhot)
        }
    }

    /**
     * Resets the game for a new round (keeping players and settings).
     */
    fun resetForNewRound() {
        deck.reset()
        pile.clear()
        market.clear()
        demandedSuit = null
        gameActive = false
        roundWinner = null
        lastPlayedCard = null
        pendingDrawCount = 0
        pendingDrawCardNumber = 0

        players.forEach { player ->
            player.clearHand()
            player.isActive = true
        }

        turnManager.reset()
        scoring.resetRoundScores()

        Timber.d("Game reset for new round")
    }
}

// Result types for API responses

sealed class PlayResult {
    object CardPlayed : PlayResult()
    object HoldOnPlayed : PlayResult()
    object PickTwoPlayed : PlayResult()
    object PickThreePlayedd : PlayResult()
    object SuspensionPlayed : PlayResult()
    object GeneralMarketPlayed : PlayResult()
    object WhotPlayed : PlayResult()
    object RoundWon : PlayResult()
    object GameNotActive : PlayResult()
    object NotYourTurn : PlayResult()
    object NotAITurn : PlayResult()
    object InvalidPlay : PlayResult()
    object InvalidDefense : PlayResult()
    object CardNotInHand : PlayResult()
    object AIDrawn : PlayResult()
}

sealed class DrawResult {
    object DrawCompleted : DrawResult()
    object NoValidPlayAfterDraw : DrawResult()
    object GameNotActive : DrawResult()
    object NotYourTurn : DrawResult()
}

data class GameState(
    val currentPlayer: Player,
    val players: List<Player>,
    val callCard: Card?,
    val playerHandSizes: Map<String, Int>,
    val deckRemaining: Int,
    val demandedSuit: CardSuit?,
    val gameActive: Boolean,
    val roundWinner: Player?,
    val pendingDrawCount: Int,
)

data class RoundSummary(
    val roundWinner: Player,
    val roundScores: Map<String, Int>, // playerId -> score
    val cumulativeScores: Map<String, Int>, // playerId -> cumulative score
)
