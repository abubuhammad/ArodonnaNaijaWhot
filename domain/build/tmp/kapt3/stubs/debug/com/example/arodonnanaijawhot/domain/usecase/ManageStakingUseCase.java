package com.example.arodonnanaijawhot.domain.usecase;

/**
 * Use case for managing staking games.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J.\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tJ\u0016\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t\u00a8\u0006\u0010"}, d2 = {"Lcom/example/arodonnanaijawhot/domain/usecase/ManageStakingUseCase;", "", "()V", "calculatePotentialPayout", "", "stakeAmount", "createStakingGame", "Lcom/example/arodonnanaijawhot/domain/model/StakingGame;", "gameId", "", "player1Id", "player2Id", "currency", "settleStakingGame", "game", "winnerId", "domain_debug"})
public final class ManageStakingUseCase {
    
    @javax.inject.Inject()
    public ManageStakingUseCase() {
        super();
    }
    
    /**
     * Creates a new staking game.
     */
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.domain.model.StakingGame createStakingGame(@org.jetbrains.annotations.NotNull()
    java.lang.String gameId, @org.jetbrains.annotations.NotNull()
    java.lang.String player1Id, @org.jetbrains.annotations.NotNull()
    java.lang.String player2Id, double stakeAmount, @org.jetbrains.annotations.NotNull()
    java.lang.String currency) {
        return null;
    }
    
    /**
     * Settles the stake after game completion.
     * Winner gets 90% of the pot, 10% goes to admin.
     */
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.domain.model.StakingGame settleStakingGame(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.domain.model.StakingGame game, @org.jetbrains.annotations.NotNull()
    java.lang.String winnerId) {
        return null;
    }
    
    /**
     * Calculates the potential payout for a staking game.
     */
    public final double calculatePotentialPayout(double stakeAmount) {
        return 0.0;
    }
}