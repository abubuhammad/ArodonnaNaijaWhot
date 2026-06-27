package com.example.arodonnanaijawhot.gameengine.model

/**
 * Represents a player in the game.
 */
data class Player(
    val id: String,
    val name: String,
    val isAI: Boolean = false,
    val hand: MutableList<Card> = mutableListOf(),
    var score: Int = 0,
    var isActive: Boolean = true, // Whether player is still in the game
) {
    /**
     * Adds a card to the player's hand.
     */
    fun addCard(card: Card) {
        hand.add(card)
    }

    /**
     * Adds multiple cards to the player's hand.
     */
    fun addCards(cards: List<Card>) {
        hand.addAll(cards)
    }

    /**
     * Removes a card from the player's hand.
     */
    fun removeCard(card: Card): Boolean = hand.remove(card)

    /**
     * Removes multiple cards from the player's hand (used for defense cascades).
     */
    fun removeCards(cards: List<Card>): Boolean = hand.removeAll(cards.toSet())

    /**
     * Returns the number of cards in the player's hand.
     */
    fun handSize(): Int = hand.size

    /**
     * Checks if the player has won (hand is empty).
     */
    fun hasWon(): Boolean = hand.isEmpty()

    /**
     * Gets all valid cards the player can play given the call card and demanded suit.
     */
    fun getValidPlays(callCard: Card, demandedSuit: CardSuit? = null): List<Card> {
        return hand.filter { card ->
            GameRules.canPlayCard(card, callCard, demandedSuit)
        }
    }

    /**
     * Clears the player's hand (for game reset).
     */
    fun clearHand() {
        hand.clear()
    }

    /**
     * Calculates the player's current score based on their hand.
     */
    fun calculateCurrentScore(): Int = GameRules.calculateScore(hand)

    override fun toString(): String = "$name (${hand.size} cards, Score: $score)"
}
