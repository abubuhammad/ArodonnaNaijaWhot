package com.example.arodonnanaijawhot.domain.usecase;

/**
 * Use case for creating a new Whot game.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u001e\u0010\b\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006J\u0014\u0010\u0010\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n\u00a8\u0006\u0011"}, d2 = {"Lcom/example/arodonnanaijawhot/domain/usecase/CreateGameUseCase;", "", "()V", "createCasualGame", "Lcom/example/arodonnanaijawhot/gameengine/GameEngine;", "humanPlayer", "Lcom/example/arodonnanaijawhot/gameengine/model/Player;", "aiPlayer", "createOfflineGame", "players", "", "handSize", "", "createStakingGame", "player1", "player2", "createTournamentGame", "domain_debug"})
public final class CreateGameUseCase {
    
    @javax.inject.Inject()
    public CreateGameUseCase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.gameengine.GameEngine createOfflineGame(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.arodonnanaijawhot.gameengine.model.Player> players, int handSize) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.gameengine.GameEngine createCasualGame(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.gameengine.model.Player humanPlayer, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.gameengine.model.Player aiPlayer) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.gameengine.GameEngine createStakingGame(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.gameengine.model.Player player1, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.gameengine.model.Player player2) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.gameengine.GameEngine createTournamentGame(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.arodonnanaijawhot.gameengine.model.Player> players) {
        return null;
    }
}