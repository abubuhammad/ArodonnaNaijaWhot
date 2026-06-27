package com.example.arodonnanaijawhot.presentation.viewmodel;

/**
 * ViewModel for managing the Nigerian Whot game flow and UI state.
 *
 * Responsibilities:
 * - Creates and manages game instances.
 * - Handles player moves and AI moves.
 * - Exposes game state to the UI via StateFlow.
 * - Triggers voice announcements for game events.
 * - Manages audio and card skin assets during gameplay.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u001c\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00102\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0002J\b\u00103\u001a\u00020/H\u0002J\b\u00104\u001a\u00020/H\u0002J\u0006\u00105\u001a\u00020/J\u0006\u00106\u001a\u00020/J\u0006\u00107\u001a\u000208J\u000e\u00109\u001a\u0002082\u0006\u00100\u001a\u00020\u0010J\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0010\u0010;\u001a\u00020/2\u0006\u0010<\u001a\u00020=H\u0002J\u0010\u0010>\u001a\u00020/2\u0006\u0010<\u001a\u00020?H\u0002J\u0010\u0010@\u001a\u00020/2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010C\u001a\u00020/2\u0006\u0010A\u001a\u00020BH\u0002J\u000e\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020\u0012J\b\u0010F\u001a\u00020/H\u0002J\b\u0010G\u001a\u00020/H\u0014J\u001a\u0010H\u001a\u00020/2\u0006\u00100\u001a\u00020\u00102\n\b\u0002\u00101\u001a\u0004\u0018\u000102J\b\u0010I\u001a\u00020/H\u0002J\b\u0010J\u001a\u00020/H\u0002J\u000e\u0010K\u001a\u00020/2\u0006\u0010L\u001a\u00020\u0012J\u000e\u0010M\u001a\u00020/2\u0006\u0010N\u001a\u00020\u0012J\u0006\u0010O\u001a\u00020/J\u0014\u0010P\u001a\u00020/2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fJ\b\u0010R\u001a\u00020/H\u0002R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0019\u0010\'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u000e\u0010)\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010 \u00a8\u0006S"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/viewmodel/GameViewModel;", "Landroidx/lifecycle/ViewModel;", "audioManager", "Lcom/example/arodonnanaijawhot/presentation/service/AudioManager;", "cardSkinManager", "Lcom/example/arodonnanaijawhot/presentation/service/CardSkinManager;", "createGameUseCase", "Lcom/example/arodonnanaijawhot/domain/usecase/CreateGameUseCase;", "socketService", "Lcom/example/arodonnanaijawhot/data/remote/SocketIOService;", "ttsService", "Lcom/example/arodonnanaijawhot/presentation/service/TextToSpeechService;", "(Lcom/example/arodonnanaijawhot/presentation/service/AudioManager;Lcom/example/arodonnanaijawhot/presentation/service/CardSkinManager;Lcom/example/arodonnanaijawhot/domain/usecase/CreateGameUseCase;Lcom/example/arodonnanaijawhot/data/remote/SocketIOService;Lcom/example/arodonnanaijawhot/presentation/service/TextToSpeechService;)V", "_currentPlayerHandFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/example/arodonnanaijawhot/gameengine/model/Card;", "_gameMessageFlow", "", "_gameOverFlow", "", "_gameStateFlow", "Lcom/example/arodonnanaijawhot/gameengine/GameState;", "_matchmakingStatusFlow", "Lcom/example/arodonnanaijawhot/presentation/viewmodel/MatchmakingStatus;", "_voiceAnnouncementFlow", "aiDelayMs", "", "currentGameId", "currentPlayerHandFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentPlayerHandFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "gameEngine", "Lcom/example/arodonnanaijawhot/gameengine/GameEngine;", "gameMessageFlow", "getGameMessageFlow", "gameOverFlow", "getGameOverFlow", "gameStateFlow", "getGameStateFlow", "isMultiplayer", "matchmakingStatusFlow", "getMatchmakingStatusFlow", "voiceAnnouncementFlow", "getVoiceAnnouncementFlow", "announceCardPlay", "", "card", "demandedSuit", "Lcom/example/arodonnanaijawhot/gameengine/model/CardSuit;", "announceDrawCard", "announceGameStart", "drawFromMarket", "endRound", "getCardBackResource", "", "getCardResource", "getValidPlays", "handleDrawResult", "result", "Lcom/example/arodonnanaijawhot/gameengine/DrawResult;", "handlePlayResult", "Lcom/example/arodonnanaijawhot/gameengine/PlayResult;", "handleRemoteCardPlay", "data", "Lorg/json/JSONObject;", "handleRemoteDraw", "initializeMultiplayer", "gameId", "makeAIMove", "onCleared", "playCard", "scheduleAIMove", "setupSocketListeners", "startCasualGame", "humanPlayerName", "startMatchmaking", "gameMode", "startNewRound", "startTournamentGame", "playerNames", "updateGameState", "presentation_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class GameViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.presentation.service.AudioManager audioManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.presentation.service.CardSkinManager cardSkinManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.domain.usecase.CreateGameUseCase createGameUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.data.remote.SocketIOService socketService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.presentation.service.TextToSpeechService ttsService = null;
    @org.jetbrains.annotations.Nullable()
    private com.example.arodonnanaijawhot.gameengine.GameEngine gameEngine;
    private long aiDelayMs = 1500L;
    private boolean isMultiplayer = false;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String currentGameId;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.arodonnanaijawhot.gameengine.GameState> _gameStateFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.arodonnanaijawhot.gameengine.GameState> gameStateFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.example.arodonnanaijawhot.gameengine.model.Card>> _currentPlayerHandFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.arodonnanaijawhot.gameengine.model.Card>> currentPlayerHandFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _gameMessageFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> gameMessageFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _voiceAnnouncementFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> voiceAnnouncementFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.arodonnanaijawhot.presentation.viewmodel.MatchmakingStatus> _matchmakingStatusFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.arodonnanaijawhot.presentation.viewmodel.MatchmakingStatus> matchmakingStatusFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _gameOverFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> gameOverFlow = null;
    
    @javax.inject.Inject()
    public GameViewModel(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.service.AudioManager audioManager, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.service.CardSkinManager cardSkinManager, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.domain.usecase.CreateGameUseCase createGameUseCase, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.SocketIOService socketService, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.service.TextToSpeechService ttsService) {
        super();
    }
    
    @java.lang.Override()
    protected void onCleared() {
    }
    
    private final void setupSocketListeners() {
    }
    
    /**
     * Initializes multiplayer game.
     */
    public final void initializeMultiplayer(@org.jetbrains.annotations.NotNull()
    java.lang.String gameId) {
    }
    
    /**
     * Starts matchmaking for a game mode.
     */
    public final void startMatchmaking(@org.jetbrains.annotations.NotNull()
    java.lang.String gameMode) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.arodonnanaijawhot.gameengine.GameState> getGameStateFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.arodonnanaijawhot.gameengine.model.Card>> getCurrentPlayerHandFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getGameMessageFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getVoiceAnnouncementFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.arodonnanaijawhot.presentation.viewmodel.MatchmakingStatus> getMatchmakingStatusFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getGameOverFlow() {
        return null;
    }
    
    /**
     * Starts a casual offline game (human vs AI).
     */
    public final void startCasualGame(@org.jetbrains.annotations.NotNull()
    java.lang.String humanPlayerName) {
    }
    
    /**
     * Starts a tournament game with multiple players.
     */
    public final void startTournamentGame(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> playerNames) {
    }
    
    /**
     * Plays a card from the current player's hand.
     * @param card The card to play.
     * @param demandedSuit Optional suit to demand if playing Whot-20.
     */
    public final void playCard(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.gameengine.model.Card card, @org.jetbrains.annotations.Nullable()
    com.example.arodonnanaijawhot.gameengine.model.CardSuit demandedSuit) {
    }
    
    /**
     * Draws from the market when the player has no valid play.
     */
    public final void drawFromMarket() {
    }
    
    private final void handleRemoteCardPlay(org.json.JSONObject data) {
    }
    
    private final void handleRemoteDraw(org.json.JSONObject data) {
    }
    
    /**
     * Schedules an AI move after a delay for better UX.
     */
    private final void scheduleAIMove() {
    }
    
    /**
     * Executes the current player's AI move.
     */
    private final void makeAIMove() {
    }
    
    /**
     * Ends the current round and updates scores.
     */
    public final void endRound() {
    }
    
    /**
     * Resets the game for a new round.
     */
    public final void startNewRound() {
    }
    
    /**
     * Updates UI state from the current game state.
     */
    private final void updateGameState() {
    }
    
    /**
     * Handles play results and updates game state.
     */
    private final void handlePlayResult(com.example.arodonnanaijawhot.gameengine.PlayResult result) {
    }
    
    /**
     * Handles draw results.
     */
    private final void handleDrawResult(com.example.arodonnanaijawhot.gameengine.DrawResult result) {
    }
    
    private final void announceGameStart() {
    }
    
    private final void announceCardPlay(com.example.arodonnanaijawhot.gameengine.model.Card card, com.example.arodonnanaijawhot.gameengine.model.CardSuit demandedSuit) {
    }
    
    private final void announceDrawCard() {
    }
    
    /**
     * Gets the resource ID for a specific card based on current skin.
     */
    public final int getCardResource(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.gameengine.model.Card card) {
        return 0;
    }
    
    /**
     * Gets the resource ID for the card back based on current skin.
     */
    public final int getCardBackResource() {
        return 0;
    }
    
    /**
     * Gets valid plays for the current human player.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.arodonnanaijawhot.gameengine.model.Card> getValidPlays() {
        return null;
    }
}