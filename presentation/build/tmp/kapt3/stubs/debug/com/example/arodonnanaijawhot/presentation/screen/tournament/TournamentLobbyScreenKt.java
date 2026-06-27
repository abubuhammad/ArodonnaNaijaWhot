package com.example.arodonnanaijawhot.presentation.screen.tournament;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aB\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003\u001a\u001a\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\rH\u0003\u001a \u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0006H\u0003\u001a\u001e\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003\u001a:\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003\u001a2\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007\u00a8\u0006 "}, d2 = {"CreateTournamentDialog", "", "onConfirm", "Lkotlin/Function4;", "", "", "", "", "onDismiss", "Lkotlin/Function0;", "InfoChip", "text", "modifier", "Landroidx/compose/ui/Modifier;", "LeaderboardRow", "rank", "playerName", "score", "TournamentCard", "tournament", "Lcom/example/arodonnanaijawhot/domain/model/Tournament;", "onJoin", "TournamentDetailsView", "onStartGame", "onNextRound", "onBack", "TournamentLobbyScreen", "viewModel", "Lcom/example/arodonnanaijawhot/presentation/viewmodel/TournamentViewModel;", "onTournamentSelected", "Lkotlin/Function1;", "onNavigateBack", "presentation_debug"})
public final class TournamentLobbyScreenKt {
    
    /**
     * Tournament Lobby Screen - Join/Create tournaments and view leaderboard.
     */
    @androidx.compose.runtime.Composable()
    public static final void TournamentLobbyScreen(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.viewmodel.TournamentViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.example.arodonnanaijawhot.domain.model.Tournament, kotlin.Unit> onTournamentSelected, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack) {
    }
    
    /**
     * Tournament Card for list view.
     */
    @androidx.compose.runtime.Composable()
    private static final void TournamentCard(com.example.arodonnanaijawhot.domain.model.Tournament tournament, kotlin.jvm.functions.Function0<kotlin.Unit> onJoin) {
    }
    
    /**
     * Info chip component.
     */
    @androidx.compose.runtime.Composable()
    private static final void InfoChip(java.lang.String text, androidx.compose.ui.Modifier modifier) {
    }
    
    /**
     * Tournament Details View - Shows current tournament state.
     */
    @androidx.compose.runtime.Composable()
    private static final void TournamentDetailsView(com.example.arodonnanaijawhot.domain.model.Tournament tournament, kotlin.jvm.functions.Function0<kotlin.Unit> onStartGame, kotlin.jvm.functions.Function0<kotlin.Unit> onNextRound, kotlin.jvm.functions.Function0<kotlin.Unit> onBack) {
    }
    
    /**
     * Leaderboard row component.
     */
    @androidx.compose.runtime.Composable()
    private static final void LeaderboardRow(int rank, java.lang.String playerName, int score) {
    }
    
    /**
     * Create Tournament Dialog.
     */
    @androidx.compose.runtime.Composable()
    private static final void CreateTournamentDialog(kotlin.jvm.functions.Function4<? super java.lang.String, ? super java.util.List<java.lang.String>, ? super java.lang.Integer, ? super java.lang.Double, kotlin.Unit> onConfirm, kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss) {
    }
}