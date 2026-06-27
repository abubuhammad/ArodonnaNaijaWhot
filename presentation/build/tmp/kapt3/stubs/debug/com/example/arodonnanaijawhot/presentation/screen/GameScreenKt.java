package com.example.arodonnanaijawhot.presentation.screen;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007\u001a\u001a\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001a.\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0007\u001a0\u0010\u0010\u001a\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001aF\u0010\u0016\u001a\u00020\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u001a2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001a&\u0010\u001b\u001a\u00020\u00012\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010\u001a2\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u00a8\u0006\u001e"}, d2 = {"CallCard", "", "card", "Lcom/example/arodonnanaijawhot/gameengine/model/Card;", "viewModel", "Lcom/example/arodonnanaijawhot/presentation/viewmodel/GameViewModel;", "GameScreen", "modifier", "Landroidx/compose/ui/Modifier;", "MarketPile", "count", "", "isMyTurn", "", "onClick", "Lkotlin/Function0;", "OpponentsTopSection", "opponents", "", "Lcom/example/arodonnanaijawhot/gameengine/model/Player;", "currentPlayerId", "", "PlayerHandRow", "hand", "selectedCard", "onCardClick", "Lkotlin/Function1;", "WhotSuitSelector", "onSuitSelected", "Lcom/example/arodonnanaijawhot/gameengine/model/CardSuit;", "presentation_debug"})
public final class GameScreenKt {
    
    /**
     * Main game screen for Nigerian Whot.
     * Landscape-only layout matching the traditional "wooden table" design.
     */
    @androidx.compose.runtime.Composable()
    public static final void GameScreen(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.viewmodel.GameViewModel viewModel, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void OpponentsTopSection(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.arodonnanaijawhot.gameengine.model.Player> opponents, @org.jetbrains.annotations.NotNull()
    java.lang.String currentPlayerId, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.viewmodel.GameViewModel viewModel, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void MarketPile(int count, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.viewmodel.GameViewModel viewModel, boolean isMyTurn, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void CallCard(@org.jetbrains.annotations.Nullable()
    com.example.arodonnanaijawhot.gameengine.model.Card card, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.viewmodel.GameViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void PlayerHandRow(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.arodonnanaijawhot.gameengine.model.Card> hand, @org.jetbrains.annotations.Nullable()
    com.example.arodonnanaijawhot.gameengine.model.Card selectedCard, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.example.arodonnanaijawhot.gameengine.model.Card, kotlin.Unit> onCardClick, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.viewmodel.GameViewModel viewModel, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void WhotSuitSelector(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.example.arodonnanaijawhot.gameengine.model.CardSuit, kotlin.Unit> onSuitSelected, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
}