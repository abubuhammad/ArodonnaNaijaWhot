package com.example.arodonnanaijawhot.gameengine.model

/**
 * Enforces the Nigerian Whot game rules.
 *
 * Core Rules:
 * - A card can be played if it matches the top card by SUIT or NUMBER.
 * - Special cards have specific effects:
 *   - 1 (Hold On): Player plays again, next player skips.
 *   - 2 (Pick Two): Next player must draw 2 cards, or play another 2 to defend.
 *   - 5 (Pick Three): Next player must draw 3 cards, or play a 5 to defend.
 *   - 8 (Suspension): Next player is suspended (skipped).
 *   - 14 (General Market): All other players draw 1 card, then this player plays again.
 *   - 20 (Whot): Can be played on any card. Player demands a suit; next player must play that suit.
 * - Whot-20 cannot be played on other special cards (1, 2, 5, 8, 14).
 * - When the market (draw pile) empties, all cards under the call card are recycled, shuffled, and used as new market.
 */
object GameRules {

    /**
     * Checks if a card can be played on top of the call card (current top of the pile).
     * @param cardToPlay The card the player wants to play.
     * @param callCard The current top of the pile.
     * @param demandedSuit The demanded suit (if the previous card was a Whot-20), or null.
     * @return True if the move is legal.
     */
    fun canPlayCard(cardToPlay: Card, callCard: Card, demandedSuit: CardSuit? = null): Boolean {
        // If a suit is demanded (from a Whot-20), the card must match the demanded suit
        if (demandedSuit != null && cardToPlay.suit != demandedSuit) {
            return false
        }

        // Whot-20 can always be played (unless there's a demanded suit and card doesn't match)
        if (cardToPlay.isWhotCard) {
            return true
        }

        // Special rule: Whot-20 cannot be played on other special cards
        if (callCard.isSpecialCard && !callCard.isWhotCard && !cardToPlay.isWhotCard) {
            // Normal play: match by suit or number
            return cardToPlay.suit == callCard.suit || cardToPlay.number == callCard.number
        }

        // Normal matching: suit or number
        return cardToPlay.suit == callCard.suit || cardToPlay.number == callCard.number
    }

    /**
     * Determines the effect of playing a special card.
     * @param card The special card being played.
     * @return A SpecialCardEffect describing what happens.
     */
    fun getCardEffect(card: Card): SpecialCardEffect = when {
        !card.isSpecialCard -> SpecialCardEffect.None

        card.number == 1 -> SpecialCardEffect.HoldOn // Play again, skip next

        card.number == 2 -> SpecialCardEffect.PickTwo // Draw 2 or defend

        card.number == 5 -> SpecialCardEffect.PickThree // Draw 3 or defend

        card.number == 8 -> SpecialCardEffect.Suspension // Skip next

        card.number == 14 -> SpecialCardEffect.GeneralMarket // All draw 1, play again

        card.number == 20 -> SpecialCardEffect.Whot // Change demanded suit

        else -> SpecialCardEffect.None
    }

    /**
     * Checks if a player can defend against a Draw card (2 or 5) by playing another Draw card.
     * @param defenseCard The card the defending player plays.
     * @param originalCardNumber The number of the original card (2 or 5).
     * @return True if the defense is valid.
     */
    fun isValidDefense(defenseCard: Card, originalCardNumber: Int): Boolean {
        // Can only defend against 2 with 2, or 5 with 5
        return when (originalCardNumber) {
            2 -> defenseCard.number == 2
            5 -> defenseCard.number == 5
            else -> false
        }
    }

    /**
     * Determines how many cards should be drawn based on the card played.
     * @param card The card that triggered the draw.
     * @return Number of cards to draw.
     */
    fun getCardsToDrawForCard(card: Card): Int = when (card.number) {
        2 -> 2
        5 -> 3
        else -> 0
    }

    /**
     * Calculates the total score for a player's hand.
     * @param hand The list of cards remaining in the player's hand.
     * @return Total score (sum of card values; star cards count as inner value).
     */
    fun calculateScore(hand: List<Card>): Int {
        return hand.sumOf { card ->
            when {
                card.suit == CardSuit.STAR -> card.number * 2
                card.number == 20 -> 20
                else -> card.number
            }
        }
    }
}

sealed class SpecialCardEffect {
    object None : SpecialCardEffect()
    object HoldOn : SpecialCardEffect() // Play again, skip all others
    object PickTwo : SpecialCardEffect() // Next player draws 2 (can be defended)
    object PickThree : SpecialCardEffect() // Next player draws 3 (can be defended)
    object Suspension : SpecialCardEffect() // Next player is suspended
    object GeneralMarket : SpecialCardEffect() // All others draw 1, play again
    object Whot : SpecialCardEffect() // Demanded suit change
}
