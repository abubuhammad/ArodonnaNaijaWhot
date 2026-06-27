package com.example.arodonnanaijawhot.gameengine.model

import kotlin.random.Random

/**
 * Represents the Nigerian Whot deck of 54 cards.
 *
 * Composition:
 * - Circles (1-14 except 6,9): 12 cards
 * - Triangles (1-14 except 6,9): 12 cards
 * - Crosses (1-14 except 4,6,8,9,12): 9 cards
 * - Squares (1-14 except 4,6,8,9,12): 9 cards
 * - Stars (1-8 except 6): 7 cards
 * - Whot-20 (20): 5 cards
 */
class Deck(private val random: Random = Random.Default) {
    internal val cards = mutableListOf<Card>()

    init {
        createDeck()
    }

    private fun createDeck() {
        cards.clear()

        // Circles 1-14 (except 6, 9)
        listOf(1, 2, 3, 4, 5, 7, 8, 10, 11, 12, 13, 14).forEach { number ->
            cards.add(Card(CardSuit.CIRCLE, number))
        }

        // Triangles 1-14 (except 6, 9)
        listOf(1, 2, 3, 4, 5, 7, 8, 10, 11, 12, 13, 14).forEach { number ->
            cards.add(Card(CardSuit.TRIANGLE, number))
        }

        // Crosses 1-14 (except 4, 6, 8, 9, 12)
        listOf(1, 2, 3, 5, 7, 10, 11, 13, 14).forEach { number ->
            cards.add(Card(CardSuit.CROSS, number))
        }

        // Squares 1-14 (except 4, 6, 8, 9, 12)
        listOf(1, 2, 3, 5, 7, 10, 11, 13, 14).forEach { number ->
            cards.add(Card(CardSuit.SQUARE, number))
        }

        // Stars 1-14 (except 6, 9, 12)
        listOf(1, 2, 3, 4, 5, 7, 8).forEach { number ->
            cards.add(Card(CardSuit.STAR, number))
        }

        // Whot-20 (5 cards)
        repeat(5) {
            cards.add(Card(CardSuit.WHOT, 20))
        }

        shuffle()
    }

    /**
     * Shuffles the deck in-place.
     */
    fun shuffle() {
        cards.shuffle(random)
    }

    /**
     * Draws and removes a card from the top of the deck.
     * @return The top card, or null if deck is empty.
     */
    fun draw(): Card? = if (cards.isNotEmpty()) cards.removeAt(0) else null

    /**
     * Draws multiple cards at once.
     * @param count Number of cards to draw.
     * @return List of drawn cards (may contain fewer than requested if deck depletes).
     */
    fun drawMultiple(count: Int): List<Card> {
        return (0 until minOf(count, cards.size)).map { cards.removeAt(0) }
    }

    /**
     * Returns the number of remaining cards in the deck.
     */
    fun remainingCount(): Int = cards.size

    /**
     * Checks if the deck is empty.
     */
    fun isEmpty(): Boolean = cards.isEmpty()

    /**
     * Resets the deck to a full, shuffled state.
     */
    fun reset() {
        createDeck()
    }

    /**
     * Returns a copy of all remaining cards in the deck (for testing/debugging).
     */
    fun peekAll(): List<Card> = cards.toList()

    /**
     * Adds cards to the deck.
     * @param newCards Cards to add to the deck.
     */
    fun addCards(newCards: List<Card>) {
        cards.addAll(newCards)
    }
}
