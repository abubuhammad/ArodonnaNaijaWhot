# Nigerian Whot Card Game - Android App

A production-ready Nigerian Whot card game app built with **Kotlin**, **Jetpack Compose**, and **clean architecture**. Supports three game modes (Casual, 2-Player Staking, Tournament), real-time multiplayer, wallet management with Naira and crypto, and voice announcements.

---

## 🎮 Features

### Game Modes
- **Casual Play**: Practice against AI with no stakes
- **2-Player Staking**: Compete with real money (NGN or crypto)
- **Tournament**: 4+ players, cumulative scoring over multiple rounds

### Game Features
- **Complete Nigerian Whot Rules**: 54-card deck, special cards, star card mechanics
- **AI Opponent**: Rule-based AI with strategic card selection
- **Voice Announcements**: TTS for all game events
- **Real-time Multiplayer**: Socket.IO integration (stub ready)
- **Game History**: Track all games locally

### Wallet Features
- **Dual Currency Support**: Nigerian Naira (NGN) and USDT
- **Secure Transactions**: Escrow-based staking settlement
- **Payment Integration**: Paystack/Flutterwave (stub ready)
- **Crypto Deposits**: Auto-generated deposit addresses
- **Transaction History**: Full tracking locally and server-side

### User Features
- **Email Authentication**: Sign up / Login
- **User Profiles**: Display names and stats
- **Leaderboard**: Global rankings
- **Settings**: Voice toggle, theme, language

---

## 📱 Project Structure

```
ArodonnaNaijaWhot/
├── app/                          # Main Android app module
│   ├── src/main/java/com/example/arodonnanaijawhot/
│   │   ├── MainActivity.kt        # Navigation and entry point
│   │   ├── WhotApplication.kt     # Hilt setup
│   └── build.gradle.kts
│
├── core/                          # Shared utilities and extensions
│   ├── extension/
│   │   └── FlowExtensions.kt
│   └── util/
│       └── Result.kt              # Sealed class for API results
│
├── game-engine/                   # Pure Kotlin game logic (NO Android deps)
│   ├── model/
│   │   ├── Card.kt                # Card representation (54-card deck)
│   │   ├── Deck.kt                # Deck management with recycling
│   │   ├── GameRules.kt           # All Nigerian Whot rules
│   │   ├── Player.kt              # Player hand and state
│   │   ├── TurnManager.kt         # Turn order and flow
│   │   └── Scoring.kt             # Score calculation
│   ├── ai/
│   │   └── WhotAI.kt              # Rule-based AI opponent
│   └── GameEngine.kt              # Main orchestrator
│
├── domain/                        # Business logic and use cases
│   ├── usecase/
│   │   ├── CreateGameUseCase.kt
│   │   └── TournamentAndStakingUseCase.kt
│   └── model/
│       └── GameModels.kt          # Tournament, Staking, CasualGame
│
├── data/                          # Data layer (API, DB, cache)
│   ├── model/
│   │   └── Entities.kt            # Room entities
│   ├── local/
│   │   ├── WhotDatabase.kt        # Room database
│   │   └── Daos.kt                # Data access objects
│   ├── remote/
│   │   ├── WhotApiService.kt      # Retrofit API definitions
│   │   └── SocketIOService.kt     # Real-time multiplayer
│   └── repository/
│       └── Repositories.kt        # Auth, Wallet, Staking repos
│
├── presentation/                  # UI and ViewModels
│   ├── viewmodel/
│   │   ├── GameViewModel.kt       # Game state management
│   │   ├── AuthViewModel.kt       # Authentication
│   │   └── WalletViewModel.kt     # Wallet operations
│   ├── screen/
│   │   ├── GameScreen.kt          # Main game UI
│   │   ├── auth/
│   │   │   └── AuthScreen.kt
│   │   ├── wallet/
│   │   │   └── WalletScreen.kt
│   │   ├── menu/
│   │   │   └── MainMenuScreen.kt
│   │   └── [placeholder screens]
│   ├── navigation/
│   │   └── Screen.kt              # Navigation routes
│   ├── service/
│   │   └── TextToSpeechService.kt # Voice announcements
│   └── di/
│       └── RepositoryModule.kt    # Hilt DI setup
│
├── gradle/libs.versions.toml      # Centralized dependencies
├── build.gradle.kts               # Root build config
└── settings.gradle.kts            # Module includes
```

---

## 🏗️ Architecture

### Clean Architecture Layers

```
Presentation (UI + ViewModels)
    ↓
Domain (Use Cases)
    ↓
Data (Repositories)
    ↓
Game Engine (Pure Kotlin Logic)
```

### Key Design Patterns

- **MVVM**: ViewModels expose StateFlow for reactive UI updates
- **Repository Pattern**: Abstraction over data sources
- **Dependency Injection**: Hilt for automatic wiring
- **Sealed Classes**: Type-safe result handling
- **Coroutines + Flow**: Asynchronous operations

---

## 🎲 Nigerian Whot Rules (Enforced)

### Deck Composition (54 cards)
- **Circles**: 1-14 except 6,9 (12 cards)
- **Triangles**: 1-14 except 6,9 (12 cards)
- **Crosses**: 1-14 except 4,6,8,9,12 (9 cards)
- **Squares**: 1-14 except 4,6,8,9,12 (9 cards)
- **Stars**: 1-8 except 6 (7 cards, dual values for scoring)
- **Whot-20**: (5 cards, universal wild)

### Gameplay
- **Play Card**: Match the call card by **suit** or **number**, or play Whot-20
- **Draw From Market**: If no valid play, draw until a card can be played
- **Market Recycling**: When deck empties, all cards under call card are recycled

### Special Cards
| Card | Effect | Defensible | Notes |
|------|--------|-----------|-------|
| **1** (Hold On) | Play again, skip all others | No | Non-defensible |
| **2** (Pick Two) | Next player draws 2 | Yes | Can defend with 2 |
| **5** (Pick Three) | Next player draws 3 | Yes | Can defend with 5 |
| **8** (Suspension) | Skip next player | No | Non-defensible |
| **14** (General Market) | All others draw 1, play again | No | Non-defensible |
| **20** (Whot) | Change demanded suit | No | Cannot play on other specials |

### Scoring
- **Star Cards**: Inner value = outer number × 2 (e.g., Star-3 = 6 points)
- **Whot-20**: 20 points
- **Other Cards**: Face value
- **Round Winner**: First to empty hand
- **Others**: Sum remaining card values
- **Tournament**: Cumulative lowest score across rounds

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- JDK 17+
- Kotlin 2.1.0
- Android SDK 36 (install via SDK Manager → SDK Platforms → Android 16)
- Gradle 8.x (handled automatically by the wrapper)

### Build and Run

```bash
# Clone the repository
git clone <repo-url>
cd ArodonnaNaijaWhot

# Build the project
./gradlew build

# Run on emulator or device
./gradlew installDebug

# Run unit tests
./gradlew test

# Run Android tests
./gradlew connectedAndroidTest
```

### Dependencies
See `gradle/libs.versions.toml` for all versions:
- **Jetpack Compose**: UI framework
- **Navigation Compose**: Screen navigation
- **Hilt**: Dependency injection
- **Room**: Local database
- **Retrofit**: REST API client
- **Socket.IO**: Real-time communication
- **DataStore**: Preferences
- **Timber**: Logging
- **Coroutines**: Async operations

---

## 🔧 API Mode

The app ships with **Mock API mode enabled** for local development.
You will not see "Unable to resolve host" errors — all auth, wallet,
and game data is simulated locally.

**To switch to the real backend:**
1. Deploy the backend (see documentation in your backend repo)
2. In `RepositoryModule.kt`, comment out `MockWhotApiService()`
   and uncomment `retrofit.create(WhotApiService::class.java)`
3. Update `BASE_URL` and `SOCKET_URL` in `app/build.gradle.kts` buildTypes:
   ```gradle
   buildConfigField("String", "BASE_URL", "\"https://your-real-server.com/\"")
   buildConfigField("String", "SOCKET_URL", "\"https://your-real-server.com\"")
   ```
4. Rebuild the project

For local development with an Android emulator:
- **Debug build**: Automatically connects to `http://10.0.2.2:3000` (Android emulator's localhost bridge)
- **Release build**: Connects to `https://your-real-server.com`

---

## 🔧 Configuration

### Game Engine Testing

The game engine is completely framework-independent and can be tested directly without Android dependencies:

### Game Engine Testing

The game engine is completely framework-independent. Test it directly:

```kotlin
fun testGameFlow() {
    val player1 = Player("p1", "Alice", isAI = false)
    val player2 = Player("p2", "Bob", isAI = true)
    val engine = GameEngine(listOf(player1, player2), handSize = 5)
    
    engine.startGame()
    engine.playCard("p1", player1.hand[0])
    engine.drawFromMarket("p2")
    // ... more assertions
}
```

---

## 📱 UI Flow

```
Launch App
    ↓
Auth Screen ← → [Login/Signup]
    ↓
Main Menu
    ├─→ Casual Play → Game Screen
    ├─→ 2-Player Staking → Staking Dialog → Game Screen
    ├─→ Tournament → Tournament Lobby → Game Screen
    ├─→ Wallet → Deposit/Withdraw/History
    └─→ Settings → Preferences
```

---

## 🎤 Voice Announcements

Triggered by `GameViewModel` on game events:

```kotlin
_voiceAnnouncementFlow.value = "Pick two"  // TTS plays announcement
```

**Events Announced:**
- Card plays (with card name)
- Draws
- Special card effects
- Winner announcement

---

## 💳 Staking & Settlement

### Flow
1. **Lock Stake**: Funds placed in escrow (`StakingRepository.lockStake()`)
2. **Play Game**: Game engine validates all moves
3. **Determine Winner**: Game ends when one player empties hand
4. **Settle**: Winner receives 90% of pot, 10% admin fee (`settleStake()`)

### Local Testing
Use `ManageStakingUseCase` to calculate payouts and test settlement logic.

---

## 🗄️ Database Schema

### User Entity
```sql
CREATE TABLE users (
    userId TEXT PRIMARY KEY,
    email TEXT,
    displayName TEXT,
    createdAt LONG,
    lastLoginAt LONG
);
```

### Wallet Entity
```sql
CREATE TABLE wallets (
    userId TEXT PRIMARY KEY,
    ngnBalance REAL,
    usdtBalance REAL,
    ethBalance REAL,
    updatedAt LONG
);
```

### Transactions Entity
```sql
CREATE TABLE transactions (
    id LONG PRIMARY KEY,
    userId TEXT,
    type TEXT,
    amount REAL,
    currency TEXT,
    status TEXT,
    createdAt LONG
);
```

---

## 🧪 Testing

### Unit Tests (Game Logic)
```kotlin
// game-engine module tests
@Test
fun testCardPlayValidation() {
    val circle5 = Card(CardSuit.CIRCLE, 5)
    val triangle5 = Card(CardSuit.TRIANGLE, 5)
    
    assertTrue(GameRules.canPlayCard(triangle5, circle5))
}
```

### Integration Tests
```kotlin
// Full game flow
@Test
fun testCasualGameFlow() {
    val useCase = CreateGameUseCase()
    val engine = useCase.createCasualGame(humanPlayer, aiPlayer)
    
    engine.startGame()
    // ... assertions
}
```

---

## 🔐 Security Considerations

- **Authentication**: JWT tokens (backend validates)
- **Staking**: Server-side escrow management
- **Game Validation**: Server re-validates all moves
- **Transactions**: Signed proofs for settlement
- **API**: HTTPS, token-based auth

---

## 📊 Future Enhancements

- [ ] Multiplayer real-time via Socket.IO
- [ ] Video calling for opponents
- [ ] In-game chat
- [ ] Social features (friend lists, challenges)
- [ ] Advanced AI with ML
- [ ] Blockchain for trustless staking
- [ ] Mobile payment integrations (Paystack, Flutterwave)
- [ ] Push notifications
- [ ] Replay feature
- [ ] Game analytics dashboard

---

## 📄 License

Proprietary. All rights reserved.

---

## 👨‍💻 Development Notes

### Adding a New Feature

1. **Define models** in `domain/model/`
2. **Implement use case** in `domain/usecase/`
3. **Create repository** in `data/repository/` (if data needed)
4. **Build ViewModel** in `presentation/viewmodel/`
5. **Create UI screen** in `presentation/screen/`
6. **Wire in navigation** in `MainActivity.kt`

### Common Tasks

**Add a new card effect:**
1. Define in `SpecialCardEffect` sealed class
2. Implement handling in `GameEngine.handleCardEffect()`
3. Update `GameRules.getCardEffect()`

**Add a new API endpoint:**
1. Define in `WhotApiService`
2. Create request/response data classes
3. Implement in corresponding repository
4. Wire into ViewModel

---

## 📞 Support

For issues or questions, refer to the codebase comments and architecture documentation above.

---

**Built with ❤️ for Nigerian gaming culture**
