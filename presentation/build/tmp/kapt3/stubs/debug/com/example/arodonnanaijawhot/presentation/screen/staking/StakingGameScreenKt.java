package com.example.arodonnanaijawhot.presentation.screen.staking;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0003\u001a4\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007\u001a.\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0003\u001ad\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00032\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0003\u00a8\u0006\u001d"}, d2 = {"SettlementRow", "", "label", "", "amount", "isPositive", "", "isBold", "StakingGameScreen", "gameViewModel", "Lcom/example/arodonnanaijawhot/presentation/viewmodel/GameViewModel;", "walletViewModel", "Lcom/example/arodonnanaijawhot/presentation/viewmodel/WalletViewModel;", "onGameStart", "Lkotlin/Function0;", "onNavigateBack", "StakingSettlementScreen", "stakeAmount", "", "onContinue", "StakingSetupScreen", "maxBalance", "initialStakeAmount", "opponentName", "onStakeAmountChange", "Lkotlin/Function1;", "onOpponentNameChange", "onConfirm", "onCancel", "presentation_debug"})
public final class StakingGameScreenKt {
    
    /**
     * Staking Game Screen - Setup, play, and settle staking games.
     */
    @androidx.compose.runtime.Composable()
    public static final void StakingGameScreen(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.viewmodel.GameViewModel gameViewModel, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.viewmodel.WalletViewModel walletViewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onGameStart, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack) {
    }
    
    /**
     * Staking Setup Screen - Configure stake amount and opponent.
     */
    @androidx.compose.runtime.Composable()
    private static final void StakingSetupScreen(double maxBalance, double initialStakeAmount, java.lang.String opponentName, kotlin.jvm.functions.Function1<? super java.lang.Double, kotlin.Unit> onStakeAmountChange, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onOpponentNameChange, kotlin.jvm.functions.Function0<kotlin.Unit> onConfirm, kotlin.jvm.functions.Function0<kotlin.Unit> onCancel) {
    }
    
    /**
     * Staking Settlement Screen - Show winnings/losses and settle stake.
     */
    @androidx.compose.runtime.Composable()
    private static final void StakingSettlementScreen(com.example.arodonnanaijawhot.presentation.viewmodel.WalletViewModel walletViewModel, com.example.arodonnanaijawhot.presentation.viewmodel.GameViewModel gameViewModel, double stakeAmount, kotlin.jvm.functions.Function0<kotlin.Unit> onContinue) {
    }
    
    /**
     * Settlement row component.
     */
    @androidx.compose.runtime.Composable()
    private static final void SettlementRow(java.lang.String label, java.lang.String amount, boolean isPositive, boolean isBold) {
    }
}