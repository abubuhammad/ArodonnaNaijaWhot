package com.example.arodonnanaijawhot.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.arodonnanaijawhot.gameengine.DrawResult
import com.example.arodonnanaijawhot.gameengine.GameEngine
import com.example.arodonnanaijawhot.gameengine.PlayResult
import com.example.arodonnanaijawhot.gameengine.GameState
import com.example.arodonnanaijawhot.gameengine.model.Card
import com.example.arodonnanaijawhot.gameengine.model.CardSuit
import com.example.arodonnanaijawhot.gameengine.model.Player
import com.example.arodonnanaijawhot.domain.usecase.CreateGameUseCase
import com.example.arodonnanaijawhot.data.remote.SocketIOService
import com.example.arodonnanaijawhot.presentation.model.SoundEvent
import com.example.arodonnanaijawhot.presentation.service.AudioManager
import com.example.arodonnanaijawhot.presentation.service.CardSkinManager
import com.example.arodonnanaijawhot.presentation.service.TextToSpeechService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.json.JSONObject
import timber.log.Timber
import javax.inject.Inject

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
@HiltViewModel
class GameViewModel @Inject constructor(
    private val audioManager: AudioManager,
    private val cardSkinManager: CardSkinManager,
    private val createGameUseCase: CreateGameUseCase,
    private val socketService: SocketIOService,
    private val ttsService: TextToSpeechService,
) : ViewModel() {
    private var gameEngine: GameEngine? = null
    private var aiDelayMs = 1500L // Delay AI moves for UX
    private var isMultiplayer = false
    private var currentGameId: String? = null

    init {
        setupSocketListeners()
    }

    override fun onCleared() {
        super.onCleared()
        socketService.disconnect()
        ttsService.shutdown()
    }

    private fun setupSocketListeners() {
        socketService.on("game:cardplay") { data ->
            handleRemoteCardPlay(data)
        }
        socketService.on("game:draw") { data ->
            handleRemoteDraw(data)
        }
    }

    /**
     * Initializes multiplayer game.
     */
    fun initializeMultiplayer(gameId: String) {
        isMultiplayer = true
        currentGameId = gameId
        socketService.connect()
    }

    /**
     * Starts matchmaking for a game mode.
     */
    fun startMatchmaking(gameMode: String) {
        viewModelScope.launch {
            _matchmakingStatusFlow.value = MatchmakingStatus.Searching
            // Implementation would call matchmaking API
            // For mock purposes:
            kotlinx.coroutines.delay(2000)
            val gameId = "game_${System.currentTimeMillis()}"
            _matchmakingStatusFlow.value = MatchmakingStatus.Matched(gameId, "Mock Opponent")
            initializeMultiplayer(gameId)
        }
    }

    // UI State
    private val _gameStateFlow = MutableStateFlow<GameState?>(null)
    val gameStateFlow: StateFlow<GameState?> = _gameStateFlow.asStateFlow()

    private val _currentPlayerHandFlow = MutableStateFlow<List<Card>>(emptyList())
    val currentPlayerHandFlow: StateFlow<List<Card>> = _currentPlayerHandFlow.asStateFlow()

    private val _gameMessageFlow = MutableStateFlow("")
    val gameMessageFlow: StateFlow<String> = _gameMessageFlow.asStateFlow()

    private val _voiceAnnouncementFlow = MutableStateFlow("")
    val voiceAnnouncementFlow: StateFlow<String> = _voiceAnnouncementFlow.asStateFlow()

    private val _matchmakingStatusFlow = MutableStateFlow<MatchmakingStatus>(MatchmakingStatus.Idle)
    val matchmakingStatusFlow: StateFlow<MatchmakingStatus> = _matchmakingStatusFlow.asStateFlow()

    private val _gameOverFlow = MutableStateFlow(false)
    val gameOverFlow: StateFlow<Boolean> = _gameOverFlow.asStateFlow()

    /**
     * Starts a casual offline game (human vs AI).
     */
    fun startCasualGame(humanPlayerName: String) {
        val humanPlayer = Player(
            id = "player_human",
            name = humanPlayerName,
            isAI = false,
        )
        val aiPlayer = Player(
            id = "player_ai",
            name = "AI Opponent",
            isAI = true,
        )

        gameEngine = createGameUseCase.createCasualGame(humanPlayer, aiPlayer)
        updateGameState()
        announceGameStart()
    }

    /**
     * Starts a tournament game with multiple players.
     */
    fun startTournamentGame(playerNames: List<String>) {
        require(playerNames.size >= 4) { "Tournament requires at least 4 players" }

        val players = playerNames.mapIndexed { index, name ->
            Player(
                id = "player_$index",
                name = name,
                isAI = index > 0, // First player is human, rest are AI
            )
        }

        gameEngine = createGameUseCase.createTournamentGame(players)
        updateGameState()
        announceGameStart()
    }

    /**
     * Plays a card from the current player's hand.
     * @param card The card to play.
     * @param demandedSuit Optional suit to demand if playing Whot-20.
     */
    fun playCard(card: Card, demandedSuit: CardSuit? = null) {
        val engine = gameEngine ?: return

        val result = engine.playCard(
            playerId = engine.getGameState().currentPlayer.id,
            card = card,
            demandedSuitForWhot = demandedSuit,
        )

        handlePlayResult(result)
        updateGameState()

        // Emit multiplayer event
        if (isMultiplayer) {
            currentGameId?.let { gameId ->
                socketService.emitCardPlay(
                    gameSessionId = gameId,
                    cardName = "${card.suit.name}-${card.number}", // Use standard format for remote parsing
                    playerName = engine.getGameState().currentPlayer.name
                )
            }
        }

        // Trigger voice announcements
        announceCardPlay(card)

        // If current player is AI, trigger AI move after delay
        if (!isMultiplayer && engine.getGameState().currentPlayer.isAI) {
            scheduleAIMove()
        }
    }

    /**
     * Draws from the market when the player has no valid play.
     */
    fun drawFromMarket() {
        val engine = gameEngine ?: return
        val playerId = engine.getGameState().currentPlayer.id

        val result = engine.drawFromMarket(playerId)
        handleDrawResult(result)
        updateGameState()

        // Emit multiplayer event
        if (isMultiplayer) {
            currentGameId?.let { gameId ->
                socketService.emitDraw(gameId, engine.getGameState().currentPlayer.name)
            }
        }

        announceDrawCard()

        // If current player is AI, trigger AI move
        if (!isMultiplayer && engine.getGameState().currentPlayer.isAI) {
            scheduleAIMove()
        }
    }

    private fun handleRemoteCardPlay(data: JSONObject) {
        val cardName = data.getString("cardName") // Format: "CIRCLE-5" or similar
        val playerName = data.getString("playerName")
        val demandedSuitStr = if (data.has("demandedSuit")) data.getString("demandedSuit") else null
        
        // Parse cardName back to Card object
        try {
            // Check for SUIT_NUMBER or similar format from Card.toString()
            // Our Card.toString() is "${suit.symbol}$number"
            // But for API we should use a more reliable format like "${suit.name}-$number"
            
            val parts = if (cardName.contains("-")) cardName.split("-") else emptyList()
            if (parts.size == 2) {
                val suit = CardSuit.valueOf(parts[0].uppercase())
                val number = parts[1].toInt()
                val card = Card(suit, number)
                val demandedSuit = demandedSuitStr?.let { CardSuit.valueOf(it.uppercase()) }
                
                gameEngine?.let { engine ->
                    val player = engine.getGameState().players.find { it.name == playerName }
                    player?.let {
                        val result = engine.playCard(it.id, card, demandedSuit)
                        handlePlayResult(result)
                        updateGameState()
                        announceCardPlay(card, demandedSuit)
                    }
                }
            }
        } catch (e: Exception) {
            Timber.e(e, "Failed to handle remote card play")
        }
    }

    private fun handleRemoteDraw(data: JSONObject) {
        val playerName = data.getString("playerName")
        gameEngine?.let { engine ->
            val player = engine.getGameState().players.find { it.name == playerName }
            player?.let {
                val result = engine.drawFromMarket(it.id)
                handleDrawResult(result)
                updateGameState()
                announceDrawCard()
            }
        }
    }

    /**
     * Schedules an AI move after a delay for better UX.
     */
    private fun scheduleAIMove() {
        viewModelScope.launch {
            kotlinx.coroutines.delay(aiDelayMs)
            makeAIMove()
        }
    }

    /**
     * Executes the current player's AI move.
     */
    private fun makeAIMove() {
        val engine = gameEngine ?: return
        val gameState = engine.getGameState()

        if (!gameState.gameActive || !gameState.currentPlayer.isAI) return

        val result = engine.aiMakeMove()
        handlePlayResult(result)
        updateGameState()

        if (gameState.gameActive && engine.getGameState().currentPlayer.isAI) {
            scheduleAIMove()
        }
    }

    /**
     * Ends the current round and updates scores.
     */
    fun endRound() {
        val engine = gameEngine ?: return

        val summary = engine.endRound()
        _gameMessageFlow.value = "🎉 ${summary.roundWinner.name} won the round!"
        _voiceAnnouncementFlow.value = "Winner: ${summary.roundWinner.name}"
        _gameOverFlow.value = true

        Timber.d("Round ended. Winner: ${summary.roundWinner.name}")
        Timber.d("Scores: ${summary.roundScores}")
    }

    /**
     * Resets the game for a new round.
     */
    fun startNewRound() {
        gameEngine?.resetForNewRound()
        gameEngine?.startGame()
        _gameOverFlow.value = false
        updateGameState()
        announceGameStart()
    }

    /**
     * Updates UI state from the current game state.
     */
    private fun updateGameState() {
        val engine = gameEngine ?: return
        val gameState = engine.getGameState()

        _gameStateFlow.value = gameState

        // Update current player's hand for human player
        if (!gameState.currentPlayer.isAI) {
            _currentPlayerHandFlow.value = gameState.currentPlayer.hand.toList()
        }
    }

    /**
     * Handles play results and updates game state.
     */
    private fun handlePlayResult(result: PlayResult) {
        when (result) {
            PlayResult.CardPlayed -> {
                _gameMessageFlow.value = "Card played successfully"
            }

            PlayResult.HoldOnPlayed -> {
                _gameMessageFlow.value = "Hold On! Play again, next player skipped"
            }

            PlayResult.PickTwoPlayed -> {
                _gameMessageFlow.value = "Pick Two! Next player draws 2 (or defends)"
            }

            PlayResult.PickThreePlayedd -> {
                _gameMessageFlow.value = "Pick Three! Next player draws 3 (or defends)"
            }

            PlayResult.SuspensionPlayed -> {
                _gameMessageFlow.value = "Suspension! Next player is skipped"
            }

            PlayResult.GeneralMarketPlayed -> {
                _gameMessageFlow.value = "General Market! All draw 1, you play again"
            }

            PlayResult.WhotPlayed -> {
                _gameMessageFlow.value = "Whot! Demanded suit changed"
            }

            PlayResult.RoundWon -> {
                _gameMessageFlow.value = "You won the round! 🎉"
                endRound()
            }

            else -> {
                _gameMessageFlow.value = "Invalid move"
            }
        }
    }

    /**
     * Handles draw results.
     */
    private fun handleDrawResult(result: DrawResult) {
        when (result) {
            DrawResult.DrawCompleted -> {
                _gameMessageFlow.value = "Drew a card"
            }

            DrawResult.NoValidPlayAfterDraw -> {
                _gameMessageFlow.value = "Drew a card, but still no valid play"
            }

            else -> {
                _gameMessageFlow.value = "Error drawing card"
            }
        }
    }

    // Voice Announcement Helpers

    private fun announceGameStart() {
        _voiceAnnouncementFlow.value = "Game started"
        viewModelScope.launch {
            audioManager.playSound(SoundEvent.GAME_START)
        }
    }

    private fun announceCardPlay(card: Card, demandedSuit: CardSuit? = null) {
        val cardName = when {
            card.number == 1 -> "Hold on"
            card.number == 2 -> "Pick two"
            card.number == 5 -> "Pick three"
            card.number == 8 -> "Suspension"
            card.number == 14 -> "General market"
            card.number == 20 -> "Whot, give me ${demandedSuit?.displayName ?: CardSuit.CIRCLE.displayName}"
            else -> "${card.suit.displayName} ${card.number}"
        }
        _voiceAnnouncementFlow.value = cardName
        
        // Speak via TTS
        ttsService.announceCardPlay(cardName)

        // Play corresponding sound event
        viewModelScope.launch {
            val soundEvent = when {
                card.number == 1 -> SoundEvent.CARD_SUSPEND
                card.number == 2 -> SoundEvent.CARD_PICK_TWO
                card.number == 5 -> SoundEvent.CARD_PICK_THREE
                card.number == 8 -> SoundEvent.CARD_SUSPEND
                card.number == 14 -> SoundEvent.CARD_GENERAL_MARKET
                card.number == 20 -> SoundEvent.CARD_WHOT
                else -> SoundEvent.PLAY_CARD
            }
            audioManager.playSound(soundEvent)
            
            // If Whot was played, also play the "give me" sound for the suit
            if (card.number == 20 && demandedSuit != null) {
                val demandEvent = when (demandedSuit) {
                    CardSuit.CIRCLE -> SoundEvent.DEMAND_CIRCLE
                    CardSuit.CROSS -> SoundEvent.DEMAND_CROSS
                    CardSuit.SQUARE -> SoundEvent.DEMAND_SQUARE
                    CardSuit.STAR -> SoundEvent.DEMAND_STAR
                    CardSuit.TRIANGLE -> SoundEvent.DEMAND_TRIANGLE
                    else -> null
                }
                demandEvent?.let { audioManager.playSound(it) }
            }
        }
    }

    private fun announceDrawCard() {
        _voiceAnnouncementFlow.value = "Draw card"
        ttsService.announceDraw()
        viewModelScope.launch {
            audioManager.playSound(SoundEvent.DRAW_CARD)
        }
    }

    /**
     * Gets the resource ID for a specific card based on current skin.
     */
    fun getCardResource(card: Card): Int {
        val name = when (card.number) {
            20 -> "whot_20"
            else -> "${card.suit.name.lowercase()}_${card.number}"
        }
        return cardSkinManager.getCardResourceId(name)
    }

    /**
     * Gets the resource ID for the card back based on current skin.
     */
    fun getCardBackResource(): Int {
        return cardSkinManager.getCardResourceId("back")
    }

    /**
     * Gets valid plays for the current human player.
     */
    fun getValidPlays(): List<Card> = gameEngine?.getValidPlaysForCurrent() ?: emptyList()
}

sealed class MatchmakingStatus {
    object Idle : MatchmakingStatus()
    object Searching : MatchmakingStatus()
    data class Matched(val gameId: String, val opponentName: String) : MatchmakingStatus()
    data class Error(val message: String) : MatchmakingStatus()
}
