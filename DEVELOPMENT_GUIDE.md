# Development Guide - Next Steps & Implementation Plan

This guide outlines the remaining work and how to implement each feature to production-readiness.

---

## ✅ Completed Phase 1: Foundation

### What's Done
- ✅ Multi-module architecture with clean separation
- ✅ Complete game engine with all Nigerian Whot rules
- ✅ MVVM + StateFlow for reactive UI
- ✅ Hilt dependency injection
- ✅ Room database with DAOs
- ✅ Retrofit API service stubs
- ✅ Authentication screens and logic
- ✅ Wallet screens UI
- ✅ Navigation structure
- ✅ Socket.IO client (not wired)
- ✅ TTS service (not wired)

### Current State
- Game engine: **Fully testable and production-ready**
- UI: **Functional placeholders, requires polish**
- Networking: **Stubs ready for backend integration**
- Database: **Schema ready, operations ready**

---

## 🔧 Phase 2: Backend Integration

### 2.1 Backend API Server Setup

**What to do:**
- Set up Node.js/Express or Django backend
- Implement authentication endpoints (JWT)
- Create wallet management API
- Set up escrow system for staking

**Files to modify:**
- `RepositoryModule.kt`: Update base URL to your server
- `WhotApiService.kt`: Keep as-is (already complete)
- `Repositories.kt`: Already handles API responses

**Steps:**
```bash
# Backend setup example (Node.js)
npm init -y
npm install express jsonwebtoken bcryptjs cors
# ... create endpoints matching WhotApiService

# Test endpoint
curl -X POST http://localhost:3000/api/v1/auth/signup \
  -H "Content-Type: application/json" \
  -d '{"email":"test@example.com","password":"pwd","displayName":"Test"}'
```

**Endpoints needed:**
```
POST   /api/v1/auth/signup
POST   /api/v1/auth/login
POST   /api/v1/auth/refresh

GET    /api/v1/wallet/{userId}
POST   /api/v1/wallet/{userId}/deposit
POST   /api/v1/wallet/{userId}/crypto-address
POST   /api/v1/wallet/{userId}/withdraw
GET    /api/v1/wallet/{userId}/transactions

POST   /api/v1/stake/lock
POST   /api/v1/stake/settle

POST   /api/v1/matchmaking/queue
GET    /api/v1/matchmaking/status/{queueId}

POST   /api/v1/game/result
GET    /api/v1/game/leaderboard
```

### 2.2 Wire AuthViewModel to Use API

**File:** `AuthViewModel.kt`

Current state: ViewModels are ready, just call repo methods.

**No changes needed** - already structured for this!

---

## 🌐 Phase 3: Real-time Multiplayer

### 3.1 Socket.IO Integration

**File:** `SocketIOService.kt` (already stubbed)

**What to do:**
```kotlin
// In GameViewModel, add socket initialization
private var socketService: SocketIOService? = null

fun initializeMultiplayer(gameSessionId: String) {
    socketService = SocketIOService("https://your-server.com")
    socketService?.connect()
    
    // Listen for opponent moves
    socketService?.on("game:cardplay") { opponentMove ->
        val cardName = opponentMove.getString("cardName")
        updateGameStateFromOpponent(cardName)
    }
}
```

**Steps:**
1. Implement matching queue in ViewModel
2. Connect Socket.IO when game starts
3. Emit player moves to server
4. Listen for opponent moves
5. Sync game state between clients

**Example event flow:**
```
Client A                    Socket.IO Server           Client B
  │
  ├─ playCard(Circle-5) ──────────────────────────→ broadcast cardplay
  │                           │                         │
  │                           └─ emit to other clients ─┤
  │                                                      │
  │ ← update game state ─────── cardplay event ────────┤
```

### 3.2 Server-side Game Engine Validation

**Backend (Node.js example):**
```javascript
const { GameEngine } = require('./game-engine'); // Port engine to Node.js

// When player sends move
socket.on('game:cardplay', (data) => {
    const engine = gameState[data.gameSessionId];
    
    // Re-validate on server (same rules as client)
    const result = engine.playCard(data.playerId, data.card);
    
    if (result.isValid) {
        // Broadcast to all players
        io.emit('game:updated', engine.getGameState());
    } else {
        // Reject move
        socket.emit('game:error', { message: 'Invalid move' });
    }
});
```

### 3.3 Testing Multiplayer

```kotlin
@Test
fun testMultiplayerGameFlow() {
    // Simulate two clients
    val client1 = GameViewModel()
    val client2 = GameViewModel()
    
    // Both join game
    client1.initializeMultiplayer("game_123")
    client2.initializeMultiplayer("game_123")
    
    // Client 1 plays card
    client1.playCard(card)
    
    // Verify client 2 receives update
    Thread.sleep(1000)  // Wait for socket message
    assertEquals(expectedGameState, client2.gameStateFlow.value)
}
```

---

## 💰 Phase 4: Staking & Tournament

### 4.1 Staking Implementation

**Files:**
- `StakingRepository.kt` (ready)
- `ManageStakingUseCase.kt` (ready)
- `WalletViewModel.kt` (ready)

**Create new screen:** `StakingGameScreen.kt`

```kotlin
@Composable
fun StakingGameScreen(
    walletViewModel: WalletViewModel,
    gameViewModel: GameViewModel,
) {
    // Show stake amount selector
    // Show opponent
    // Lock funds
    // Run game
    // Settle after game ends
    
    val gameOver by gameViewModel.gameOverFlow.collectAsState()
    
    if (gameOver) {
        LaunchedEffect(Unit) {
            val winner = gameViewModel.getGameState()?.roundWinner
            walletViewModel.settleStake(
                escrowId = escrowId,
                winnerId = winner.id,
                loserIds = otherPlayers.map { it.id },
                proof = signGameResult()
            )
        }
    }
}
```

**Steps:**
1. Create staking dialog/screen
2. Let user select amount and opponent
3. Call `walletViewModel.lockStake()`
4. Run normal game
5. On game end, call `walletViewModel.settleStake()`
6. Update wallet balance

### 4.2 Tournament Implementation

**Files:**
- `ManageTournamentUseCase.kt` (ready)
- Create `TournamentViewModel.kt`

```kotlin
@HiltViewModel
class TournamentViewModel @Inject constructor(
    private val createGameUseCase: CreateGameUseCase,
    private val manageTournamentUseCase: ManageTournamentUseCase,
) : ViewModel() {
    
    private val _tournamentFlow = MutableStateFlow<Tournament?>(null)
    val tournamentFlow: StateFlow<Tournament?> = _tournamentFlow.asStateFlow()
    
    fun createTournament(playerNames: List<String>, entryFee: Double) {
        val tournament = manageTournamentUseCase.createTournament(
            tournamentId = UUID.randomUUID().toString(),
            name = "Grand Championship",
            players = playerNames.map { Player(UUID.randomUUID().toString(), it, isAI = it != "You") },
            roundsPerPlayer = 3,
            entryFee = entryFee,
            currency = "NGN"
        )
        _tournamentFlow.value = tournament
    }
    
    fun nextRound() {
        val currentTournament = _tournamentFlow.value ?: return
        _tournamentFlow.value = manageTournamentUseCase.nextRound(currentTournament)
    }
}
```

**Create screen:** `TournamentLobbyScreen.kt` (already exists as placeholder)

```kotlin
@Composable
fun TournamentLobbyScreen(
    tournamentViewModel: TournamentViewModel,
) {
    val tournament by tournamentViewModel.tournamentFlow.collectAsState()
    
    Column {
        // Show tournament info
        Text("${tournament?.name} - Round ${tournament?.currentRound}/${tournament?.roundsPerPlayer}")
        
        // Show players and scores
        tournament?.roundScores?.forEach { (playerId, score) ->
            TournamentScoreRow(playerId, score)
        }
        
        // Next round button
        Button(onClick = { tournamentViewModel.nextRound() }) {
            Text("Next Round")
        }
    }
}
```

---

## 🎤 Phase 5: Voice Announcements

### 5.1 Wire TextToSpeechService into GameViewModel

**File:** `GameViewModel.kt`

```kotlin
@HiltViewModel
class GameViewModel @Inject constructor(
    // ... existing injections
    @ApplicationContext private val context: Context,
) : ViewModel() {
    
    private val ttsService = TextToSpeechService(context)
    
    override fun onCleared() {
        super.onCleared()
        ttsService.shutdown()
    }
    
    fun playCard(card: Card, demandedSuit: CardSuit? = null) {
        // ... existing logic
        
        // Add TTS announcement
        when {
            card.number == 1 -> ttsService.announceEvent("Hold on")
            card.number == 2 -> ttsService.announceEvent("Pick two")
            card.number == 5 -> ttsService.announceEvent("Pick three")
            card.number == 8 -> ttsService.announceEvent("Suspension")
            card.number == 14 -> ttsService.announceEvent("General market")
            card.number == 20 -> ttsService.announceEvent("Whot, give me ${demandedSuit?.displayName}")
            else -> ttsService.announceCardPlay("${card.suit.symbol}${card.number}")
        }
    }
    
    fun drawFromMarket() {
        ttsService.announceDraw()
        // ... existing logic
    }
}
```

### 5.2 Settings for TTS

**Create SettingsScreen.kt** (placeholder exists):

```kotlin
@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    onMuteToggle: (Boolean) -> Unit = {},
) {
    var voiceMuted by remember { mutableStateOf(false) }
    
    Column(modifier = modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Voice Announcements")
            Switch(
                checked = !voiceMuted,
                onCheckedChange = {
                    voiceMuted = !it
                    onMuteToggle(voiceMuted)
                }
            )
        }
    }
}
```

---

## 🎨 Phase 6: UI Polish

### 6.1 Add Animations

```kotlin
@Composable
fun PlayableCard(
    card: Card,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
) {
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.1f else 1f,
        animationSpec = spring(dampingRatio = 0.55f)
    )
    
    Box(
        modifier = modifier
            .scale(scale)
            .animateContentSize()
        // ... rest of card
    )
}
```

### 6.2 Improve GameScreen Layout

- Add card animation when played
- Show opponent cards as animated stacks
- Smooth turn transitions
- Loading states

### 6.3 Add Error Handling

```kotlin
@Composable
fun GameScreen(viewModel: GameViewModel) {
    val errorMessage by viewModel.errorMessageFlow.collectAsState()
    
    if (errorMessage.isNotEmpty()) {
        Snackbar(
            action = {
                Button(onClick = { /* dismiss */ }) {
                    Text("Dismiss")
                }
            }
        ) {
            Text(errorMessage)
        }
    }
}
```

---

## 🧪 Phase 7: Testing & QA

### 7.1 Unit Tests for New Features

```kotlin
// StakingRepositoryTest
@Test
fun testLockStake() { /* ... */ }

@Test
fun testSettleStake() { /* ... */ }

// TournamentViewModelTest
@Test
fun testTournamentProgression() { /* ... */ }

@Test
fun testScoreCalculation() { /* ... */ }
```

### 7.2 Integration Tests

```kotlin
@Test
fun testFullTournamentFlow() {
    // Create tournament
    // Play multiple rounds
    // Verify scoring
    // Declare winner
}

@Test
fun testStakingGameFlow() {
    // Lock stake
    // Play game
    // Settle
    // Verify wallet updated
}
```

### 7.3 Manual Testing Checklist

```
[ ] Login/Signup flow
[ ] Casual game vs AI
[ ] 2-player staking (local)
[ ] Multiplayer online
[ ] Wallet deposit
[ ] Wallet withdrawal
[ ] Tournament creation
[ ] Tournament progression
[ ] Voice announcements
[ ] UI responsiveness
[ ] Error handling
[ ] Edge cases (last card, all draw, etc.)
```

---

## 📦 Phase 8: Deployment (1 week)

### 8.1 Release Build

```bash
# Build release APK
./gradlew bundleRelease

# Sign APK
jarsigner -verbose -sigalg SHA256withRSA -digestalg SHA-256 \
  -keystore key.jks app-release.aab app-key-alias
```

### 8.2 Google Play Store Setup

- Create app listing
- Add screenshots
- Write description
- Set pricing
- Submit for review

### 8.3 Beta Testing

- Invite beta testers via Play Store
- Gather feedback
- Fix critical bugs
- Release to production

---

## 🎯 Priority Implementation Order

### Backend Integration
1. Set up server (Node.js/Django)
2. Implement auth endpoints
3. Wire AuthViewModel to API
4. Test login/signup flow

### Multiplayer
1. Implement Socket.IO service
2. Create matchmaking queue
3. Test online PvP
4. Handle disconnections

### Staking
1. Create staking screens
2. Implement escrow logic
3. Test settlement
4. Verify wallet updates

### Tournament
1. Create tournament UI
2. Implement multi-round logic
3. Calculate prizes
4. Test full tournament flow

### Voice & Polish
1. Wire TTS service
2. Add animations
3. Improve UI
4. Polish error handling

### Testing & Release
1. Comprehensive testing
2. Bug fixes
3. Performance optimization
4. Beta release
5. Production release

---

## 🚀 Quick Start Commands

```bash
# Build project
./gradlew build

# Run tests
./gradlew test

# Run on device
./gradlew installDebug

# Check for errors
./gradlew lint

# Format code
./gradlew spotlessApply

# Generate documentation
./gradlew dokka
```

---

## 📚 Resources

- [Jetpack Compose Docs](https://developer.android.com/jetpack/compose)
- [Room Database Guide](https://developer.android.com/training/data-storage/room)
- [Hilt Documentation](https://developer.android.com/training/dependency-injection/hilt-android)
- [Socket.IO Client](https://github.com/socketio/socket.io-client-java)
- [Retrofit Guide](https://square.github.io/retrofit/)

---

## 🐛 Common Issues & Solutions

### Issue: Socket.IO connection failing
**Solution:** Check server URL and ensure CORS is enabled

### Issue: Game state out of sync
**Solution:** Server should re-validate all moves using same GameEngine

### Issue: TTS not pronouncing card names
**Solution:** Use simplified names in `announceCardPlay()` method

### Issue: Database migration errors
**Solution:** Increment version in `WhotDatabase` and handle in migration

---

## 📞 Architecture Review Checklist

Before each release:
- [ ] Game logic isolated in game-engine module
- [ ] No Android dependencies in game-engine
- [ ] ViewModels only expose StateFlow
- [ ] Repository pattern for all data access
- [ ] Error handling on all network calls
- [ ] Unit tests for business logic
- [ ] UI tests for critical flows
- [ ] Performance benchmarks passed

---

**Next: Start with backend integration. Good luck! 🚀**
