package com.example.arodonnanaijawhot.gameengine.model

/**
 * Represents a single Whot card with suit and number.
 *
 * Nigerian Whot Deck (54 cards):
 * - Circles (1-12): 12 cards
 * - Triangles (1-12): 12 cards
 * - Crosses (1-9): 9 cards
 * - Squares (1-9): 9 cards
 * - Stars (1-7): 7 cards (special dual-value system)
 * - Whot-20 (20): 5 cards (universal wild card)
 */
data class Card(
    val suit: CardSuit,
    val number: Int,
) {
    /**
     * For Star cards: outer number is used for matching,
     * inner number (outer × 2) is used for scoring.
     * Returns the outer number for all cards (for matching).
     */
    val displayNumber: Int
        get() = number

    /**
     * For Star cards, returns the inner number (score value).
     * For other cards, same as displayNumber.
     */
    fun getScoringValue(): Int = when {
        suit == CardSuit.STAR -> number * 2
        else -> number
    }

    /**
     * Whot-20 cards can only be played on non-special cards or as the opening card.
     * They cannot be played on special cards (1, 2, 5, 8, 14).
     */
    val isWhotCard: Boolean
        get() = number == 20

    /**
     * Special cards that have unique game effects.
     * - 1: Hold On (skip all, play again)
     * - 2: Pick Two (defendable with another 2)
     * - 5: Pick Three (defendable with 5)
     * - 8: Suspension (skip next player)
     * - 14: General Market (all others draw 1)
     * - 20: Whot (wild card, changes demanded suit)
     */
    val isSpecialCard: Boolean
        get() = number in listOf(1, 2, 5, 8, 14, 20)

    /**
     * Cards that are non-defensible (cannot be countered).
     */
    val isNonDefensible: Boolean
        get() = number in listOf(1, 8, 14)

    override fun toString(): String = "${suit.symbol}$number"
}

enum class CardSuit(val symbol: String, val displayName: String) {
    CIRCLE("●", "Circles"),
    TRIANGLE("▲", "Triangles"),
    CROSS("✕", "Crosses"),
    SQUARE("■", "Squares"),
    STAR("✱", "Stars"),
    WHOT("W", "Whot"),
}
