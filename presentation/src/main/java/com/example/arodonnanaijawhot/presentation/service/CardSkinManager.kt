package com.example.arodonnanaijawhot.presentation.service

import android.content.Context
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import com.example.arodonnanaijawhot.presentation.model.CardSkin
import timber.log.Timber

/**
 * Manages card skin selection and asset loading
 */
class CardSkinManager(private val context: Context) {
    
    private var currentSkin = CardSkin.DEFAULT
    
    /**
     * Get the current active card skin
     */
    fun getCurrentSkin(): CardSkin = currentSkin
    
    /**
     * Change the card skin
     * @param skin The new card skin to use
     */
    fun setSkin(skin: CardSkin) {
        currentSkin = skin
        Timber.d("Card skin changed to: ${skin.displayName}")
    }
    
    /**
     * Get all available card skins
     */
    fun getAvailableSkins(): List<CardSkin> = CardSkin.values().toList()
    
    /**
     * Get resource ID for a card image
     * @param cardName The name of the card (e.g., "circle_5", "back", "whot_20")
     * @return Resource ID or 0 if not found
     */
    fun getCardResourceId(cardName: String): Int {
        val resourceName = "${currentSkin.resourceFolder}_$cardName"
        val resourceId = context.resources.getIdentifier(
            resourceName,
            "drawable",
            context.packageName
        )
        
        if (resourceId == 0) {
            Timber.w("Card resource not found: $resourceName")
            // Fallback to default skin
            return context.resources.getIdentifier(
                "skin_default_$cardName",
                "drawable",
                context.packageName
            )
        }
        
        return resourceId
    }
    
    /**
     * Get a specific card resource name for the current skin
     */
    fun getCardResourceName(cardName: String): String {
        return "${currentSkin.resourceFolder}_$cardName"
    }
    
    /**
     * Check if a specific card exists in current skin
     */
    fun cardExists(cardName: String): Boolean {
        return getCardResourceId(cardName) != 0
    }
    
    /**
     * Get all available card names for the current skin
     * This assumes cards follow the naming pattern: shape_number
     */
    fun getAvailableCards(): List<String> {
        val cards = mutableListOf<String>()
        
        // Add back card
        if (cardExists("back")) cards.add("back")
        
        // Circle cards (1-14 except 6, 9, 12)
        for (i in 1..14) {
            val name = "circle_$i"
            if (cardExists(name)) cards.add(name)
        }
        
        // Cross cards (1-14 except 4, 6, 8, 9, 12)
        for (i in 1..14) {
            val name = "cross_$i"
            if (cardExists(name)) cards.add(name)
        }
        
        // Square cards (1-14 except 4, 6, 8, 9, 12)
        for (i in 1..14) {
            val name = "square_$i"
            if (cardExists(name)) cards.add(name)
        }
        
        // Star cards (1-14 except 6, 9, 12)
        for (i in 1..14) {
            val name = "star_$i"
            if (cardExists(name)) cards.add(name)
        }
        
        // Triangle cards (1-14 except 6, 9)
        for (i in 1..14) {
            val name = "triangle_$i"
            if (cardExists(name)) cards.add(name)
        }
        
        // Special Whot card
        if (cardExists("whot_20")) cards.add("whot_20")
        
        return cards
    }
}
