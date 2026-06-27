package com.example.arodonnanaijawhot.presentation.model

/**
 * Enumeration of all possible sound events in the game
 */
enum class SoundEvent {
    // Basic game sounds
    GAME_START,
    DRAW_CARD,
    CHANGE_CARD,
    PLAY_CARD,
    
    // Demand sounds (voice pack specific)
    DEMAND_CIRCLE,
    DEMAND_CROSS,
    DEMAND_SQUARE,
    DEMAND_STAR,
    DEMAND_TRIANGLE,
    
    // Special card sounds
    CARD_PICK_TWO,
    CARD_PICK_THREE,
    CARD_SUSPEND,
    CARD_WHOT,
    CARD_GENERAL_MARKET,
    
    // Player action sounds
    PLAYER_GIVE_ME_CIRCLE,
    PLAYER_HOLD_ON,
    PLAYER_CONTINUE,
    PLAYER_CHECK_UP,
    
    // Game state sounds
    GAME_PAUSE,
    GAME_RESUME,
    VOICE_CHANGED
}

/**
 * Voice packs available in the game
 */
enum class VoicePack(
    val displayName: String,
    val resourceName: String,
    val description: String
) {
    VOICE_1(
        displayName = "Voice Pack 1",
        resourceName = "voice1",
        description = "Default voice announcements"
    ),
    VOICE_2(
        displayName = "Voice Pack 2",
        resourceName = "voice2",
        description = "Alternative voice announcements"
    ),
    VOICE_3(
        displayName = "Voice Pack 3",
        resourceName = "voice3",
        description = "Premium voice announcements"
    );
    
    companion object {
        fun fromResourceName(name: String): VoicePack? {
            return values().find { it.resourceName == name }
        }
    }
}

/**
 * Card skin options available in the game
 */
enum class CardSkin(
    val displayName: String,
    val resourceFolder: String,
    val description: String,
    val isPremium: Boolean = false
) {
    CLASSIC(
        displayName = "Classic",
        resourceFolder = "skin_classic",
        description = "Traditional card design"
    ),
    DEFAULT(
        displayName = "Default",
        resourceFolder = "skin_default",
        description = "Modern minimalist design"
    ),
    PREMIUM(
        displayName = "Premium",
        resourceFolder = "skin_premium",
        description = "Luxury card design with special effects",
        isPremium = true
    );
    
    companion object {
        fun fromResourceFolder(folder: String): CardSkin? {
            return values().find { it.resourceFolder == folder }
        }
        
        fun getPremiumSkins(): List<CardSkin> {
            return values().filter { it.isPremium }
        }
    }
}
