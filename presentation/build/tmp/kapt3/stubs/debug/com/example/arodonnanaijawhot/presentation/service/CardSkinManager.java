package com.example.arodonnanaijawhot.presentation.service;

/**
 * Manages card skin selection and asset loading
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/service/CardSkinManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "currentSkin", "Lcom/example/arodonnanaijawhot/presentation/model/CardSkin;", "cardExists", "", "cardName", "", "getAvailableCards", "", "getAvailableSkins", "getCardResourceId", "", "getCardResourceName", "getCurrentSkin", "setSkin", "", "skin", "presentation_debug"})
public final class CardSkinManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private com.example.arodonnanaijawhot.presentation.model.CardSkin currentSkin = com.example.arodonnanaijawhot.presentation.model.CardSkin.DEFAULT;
    
    public CardSkinManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    /**
     * Get the current active card skin
     */
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.presentation.model.CardSkin getCurrentSkin() {
        return null;
    }
    
    /**
     * Change the card skin
     * @param skin The new card skin to use
     */
    public final void setSkin(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.model.CardSkin skin) {
    }
    
    /**
     * Get all available card skins
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.arodonnanaijawhot.presentation.model.CardSkin> getAvailableSkins() {
        return null;
    }
    
    /**
     * Get resource ID for a card image
     * @param cardName The name of the card (e.g., "circle_5", "back", "whot_20")
     * @return Resource ID or 0 if not found
     */
    public final int getCardResourceId(@org.jetbrains.annotations.NotNull()
    java.lang.String cardName) {
        return 0;
    }
    
    /**
     * Get a specific card resource name for the current skin
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCardResourceName(@org.jetbrains.annotations.NotNull()
    java.lang.String cardName) {
        return null;
    }
    
    /**
     * Check if a specific card exists in current skin
     */
    public final boolean cardExists(@org.jetbrains.annotations.NotNull()
    java.lang.String cardName) {
        return false;
    }
    
    /**
     * Get all available card names for the current skin
     * This assumes cards follow the naming pattern: shape_number
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getAvailableCards() {
        return null;
    }
}