package com.example.arodonnanaijawhot.domain.model;

/**
 * Represents a casual game session (no money involved).
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\tH\u00c6\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010\u00a8\u0006\u001f"}, d2 = {"Lcom/example/arodonnanaijawhot/domain/model/CasualGame;", "", "id", "", "player1", "Lcom/example/arodonnanaijawhot/gameengine/model/Player;", "player2", "winner", "createdAt", "", "(Ljava/lang/String;Lcom/example/arodonnanaijawhot/gameengine/model/Player;Lcom/example/arodonnanaijawhot/gameengine/model/Player;Lcom/example/arodonnanaijawhot/gameengine/model/Player;J)V", "getCreatedAt", "()J", "getId", "()Ljava/lang/String;", "getPlayer1", "()Lcom/example/arodonnanaijawhot/gameengine/model/Player;", "getPlayer2", "getWinner", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "domain_debug"})
public final class CasualGame {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.gameengine.model.Player player1 = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.gameengine.model.Player player2 = null;
    @org.jetbrains.annotations.Nullable()
    private final com.example.arodonnanaijawhot.gameengine.model.Player winner = null;
    private final long createdAt = 0L;
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.gameengine.model.Player component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.gameengine.model.Player component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.arodonnanaijawhot.gameengine.model.Player component4() {
        return null;
    }
    
    public final long component5() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.domain.model.CasualGame copy(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.gameengine.model.Player player1, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.gameengine.model.Player player2, @org.jetbrains.annotations.Nullable()
    com.example.arodonnanaijawhot.gameengine.model.Player winner, long createdAt) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
    
    public CasualGame(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.gameengine.model.Player player1, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.gameengine.model.Player player2, @org.jetbrains.annotations.Nullable()
    com.example.arodonnanaijawhot.gameengine.model.Player winner, long createdAt) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.gameengine.model.Player getPlayer1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.gameengine.model.Player getPlayer2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.arodonnanaijawhot.gameengine.model.Player getWinner() {
        return null;
    }
    
    public final long getCreatedAt() {
        return 0L;
    }
}