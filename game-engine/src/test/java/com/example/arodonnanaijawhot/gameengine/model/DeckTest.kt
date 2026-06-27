package com.example.arodonnanaijawhot.gameengine.model

import org.junit.Test
import org.junit.Assert.*

class DeckTest {

    @Test
    fun deckHasExactly54Cards() {
        val deck = Deck()
        assertEquals("Deck should have exactly 54 cards", 54, deck.cards.size)
    }

    @Test
    fun deckCompositionIsCorrect() {
        val deck = Deck()
        
        val bysuit = deck.cards.groupingBy { it.suit }.eachCount()
        
        assertEquals("Circles should have 12 cards (1-14 except 6,9)", 12, bysuit[CardSuit.CIRCLE])
        assertEquals("Triangles should have 12 cards (1-14 except 6,9)", 12, bysuit[CardSuit.TRIANGLE])
        assertEquals("Crosses should have 9 cards (1-14 except 4,6,8,9,12)", 9, bysuit[CardSuit.CROSS])
        assertEquals("Squares should have 9 cards (1-14 except 4,6,8,9,12)", 9, bysuit[CardSuit.SQUARE])
        assertEquals("Stars should have 7 cards (1-8 except 6)", 7, bysuit[CardSuit.STAR])
        assertEquals("Whot should have 5 cards (all 20)", 5, bysuit[CardSuit.WHOT])
    }

    @Test
    fun drawRemovesCardFromDeck() {
        val deck = Deck()
        val initialSize = deck.cards.size
        
        val card = deck.draw()
        
        assertNotNull("Draw should return a card", card)
        assertEquals("Deck size should decrease by 1", initialSize - 1, deck.cards.size)
    }

    @Test
    fun drawMultipleRemovesCorrectCount() {
        val deck = Deck()
        val initialSize = deck.cards.size
        val drawCount = 5
        
        val cards = deck.drawMultiple(drawCount)
        
        assertEquals("Should return correct number of cards", drawCount, cards.size)
        assertEquals("Deck size should decrease by draw count", initialSize - drawCount, deck.cards.size)
    }

    @Test
    fun drawMultipleDoesNotExceedDeckSize() {
        val deck = Deck()
        val allCards = deck.drawMultiple(100)  // Try to draw more than available
        
        assertEquals("Should return at most 54 cards", 54, allCards.size)
        assertEquals("Deck should be empty", 0, deck.cards.size)
    }

    @Test
    fun shuffleMaintainsDeckSize() {
        val deck = Deck()
        val initialSize = deck.cards.size
        
        deck.shuffle()
        
        assertEquals("Shuffle should not change deck size", initialSize, deck.cards.size)
    }

    @Test
    fun drawFromEmptyDeckReturnsNull() {
        val deck = Deck()
        
        // Draw all cards
        while (deck.draw() != null) { }
        
        // Next draw should return null
        val card = deck.draw()
        assertNull("Draw from empty deck should return null", card)
    }
}
