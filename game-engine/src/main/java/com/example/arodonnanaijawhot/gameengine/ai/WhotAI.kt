package com.example.arodonnanaijawhot.gameengine.ai

import com.example.arodonnanaijawhot.gameengine.model.Card
import com.example.arodonnanaijawhot.gameengine.model.CardSuit
import com.example.arodonnanaijawhot.gameengine.model.Player
import kotlin.random.Random

/**
 * Rule-based AI opponent for Nigerian Whot.
 *
 * Strategy:
 * - Prefers to play special cards (1, 2, 5, 8, 14, 20) to control the game.
 * - Then plays any valid card that reduces hand size.
 * - Draws if no valid play is available.
 * - When playing Whot-20, demands the suit it has the most of.
 * - When defending against Draw cards, defends if it reduces hand-drawing outcome.
 */
class WhotAI(private val random: Random = Random.Default) {

    /**
     * Selects the best card to play for the AI player.
     * @param hand The AI player's current hand.
     * @param callCard The current top of the pile.
     * @param demandedSuit The demanded suit (if applicable).
     * @return A Card to play, or null if no valid play exists.
     */
    fun selectCardToPlay(
        hand: List<Card>,
        callCard: Card,
        demandedSuit: CardSuit? = null,
    ): Card? {
        // Get all valid plays
        val validCards = hand.filter { card ->
            if (demandedSuit != null && !card.isWhotCard) {
                card.suit == demandedSuit
            } else {
                card.suit == callCard.suit || card.number == callCard.number || card.isWhotCard
            }
        }

        if (validCards.isEmpty()) return null

        // Prefer special cards for control
        val specialCards = validCards.filter { it.isSpecialCard }
        if (specialCards.isNotEmpty()) {
            return specialCards.random(random)
        }

        // Otherwise, play any valid card (prefer playing to reduce hand)
        return validCards.random(random)
    }

    /**
     * Determines which suit the AI should demand when playing Whot-20.
     * Strategy: Demand the suit the AI has the most cards of.
     * @param hand The AI player's current hand.
     * @return The suit to demand.
     */
    fun selectDemandedSuit(hand: List<Card>): CardSuit {
        val suitCounts = mutableMapOf<CardSuit, Int>()

        CardSuit.values().forEach { suit ->
            suitCounts[suit] = hand.count { it.suit == suit }
        }

        // Return the suit with the most cards (excluding WHOT)
        return suitCounts
            .filter { it.key != CardSuit.WHOT }
            .maxByOrNull { it.value }
            ?.key
            ?: CardSuit.CIRCLE // Default to Circle if empty
    }

    /**
     * Determines whether the AI should defend against a Draw card (2 or 5).
     * Strategy: Defend if the AI has the defense card; drawing would be worse.
     * @param hand The AI player's current hand.
     * @param drawCardNumber The number of the draw card (2 or 5).
     * @return True if the AI should defend, false otherwise.
     */
    fun shouldDefend(hand: List<Card>, drawCardNumber: Int): Boolean {
        // Can only defend with another 2 or 5
        val canDefend = hand.any { it.number == drawCardNumber }
        if (!canDefend) return false

        // Defend if it prevents drawing multiple cards
        // This is a simple heuristic: defend to avoid drawing
        return true
    }

    /**
     * Selects the defense card to play.
     * @param hand The AI player's current hand.
     * @param drawCardNumber The number of the draw card being defended against.
     * @return The defense card, or null if none available.
     */
    fun selectDefenseCard(hand: List<Card>, drawCardNumber: Int): Card? {
        return hand.find { it.number == drawCardNumber }
    }

    /**
     * Simulates AI decision-making for complex scenarios.
     * (Can be extended for more advanced strategies like lookahead.)
     */
    fun evaluateGameState(
        aiPlayer: Player,
        callCard: Card,
        demandedSuit: CardSuit?,
        otherPlayersHandSizes: List<Int>,
    ): String {
        // Simple heuristic: if AI is far behind, play more aggressively (special cards)
        val aiHandSize = aiPlayer.handSize()
        val avgOtherHandSize = if (otherPlayersHandSizes.isNotEmpty()) {
            otherPlayersHandSizes.average()
        } else {
            0.0
        }

        return when {
            aiHandSize > avgOtherHandSize -> "DEFENSIVE" // AI is behind; play special cards
            aiHandSize < avgOtherHandSize -> "AGGRESSIVE" // AI is ahead; play safely
            else -> "NEUTRAL" // Play normally
        }
    }
}
