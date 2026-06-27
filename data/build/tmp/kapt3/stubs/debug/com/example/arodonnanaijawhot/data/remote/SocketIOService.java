package com.example.arodonnanaijawhot.data.remote;

/**
 * Socket.IO service for real-time multiplayer game communication.
 *
 * Handles:
 * - Connection to multiplayer game server
 * - Game state synchronization
 * - Player move transmission
 * - Real-time events (card played, player joined, etc.)
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\nJ\u0016\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\tJ\u001e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003J\u0016\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003J*\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b0\u001aJ\u0006\u0010\u001c\u001a\u00020\u001dJ\"\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00032\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bJ\u0006\u0010 \u001a\u00020\nR,\u0010\u0005\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00070\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2 = {"Lcom/example/arodonnanaijawhot/data/remote/SocketIOService;", "", "serverUrl", "", "(Ljava/lang/String;)V", "listeners", "", "", "Lkotlin/Function1;", "Lorg/json/JSONObject;", "", "socket", "Lio/socket/client/Socket;", "connect", "disconnect", "emit", "event", "data", "emitCardPlay", "gameSessionId", "cardName", "playerName", "emitDraw", "emitGameResult", "winnerId", "scores", "", "", "isConnected", "", "on", "callback", "removeAllListeners", "data_debug"})
public final class SocketIOService {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String serverUrl = null;
    @org.jetbrains.annotations.Nullable()
    private io.socket.client.Socket socket;
    @org.jetbrains.annotations.NotNull()
    private java.util.Map<java.lang.String, java.util.List<kotlin.jvm.functions.Function1<org.json.JSONObject, kotlin.Unit>>> listeners;
    
    public SocketIOService(@org.jetbrains.annotations.NotNull()
    java.lang.String serverUrl) {
        super();
    }
    
    /**
     * Connects to the Socket.IO server.
     */
    public final void connect() {
    }
    
    /**
     * Disconnects from the server.
     */
    public final void disconnect() {
    }
    
    /**
     * Registers a listener for a specific event.
     */
    public final void on(@org.jetbrains.annotations.NotNull()
    java.lang.String event, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super org.json.JSONObject, kotlin.Unit> callback) {
    }
    
    /**
     * Emits an event to the server.
     */
    public final void emit(@org.jetbrains.annotations.NotNull()
    java.lang.String event, @org.jetbrains.annotations.NotNull()
    org.json.JSONObject data) {
    }
    
    /**
     * Emits a card play event.
     */
    public final void emitCardPlay(@org.jetbrains.annotations.NotNull()
    java.lang.String gameSessionId, @org.jetbrains.annotations.NotNull()
    java.lang.String cardName, @org.jetbrains.annotations.NotNull()
    java.lang.String playerName) {
    }
    
    /**
     * Emits a market draw event.
     */
    public final void emitDraw(@org.jetbrains.annotations.NotNull()
    java.lang.String gameSessionId, @org.jetbrains.annotations.NotNull()
    java.lang.String playerName) {
    }
    
    /**
     * Emits a game result event.
     */
    public final void emitGameResult(@org.jetbrains.annotations.NotNull()
    java.lang.String gameSessionId, @org.jetbrains.annotations.NotNull()
    java.lang.String winnerId, @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.Integer> scores) {
    }
    
    /**
     * Checks if connected to the server.
     */
    public final boolean isConnected() {
        return false;
    }
    
    /**
     * Removes all listeners.
     */
    public final void removeAllListeners() {
    }
}