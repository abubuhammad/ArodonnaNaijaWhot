# Asset Integration Quick Start

This guide shows how the audio and card skin systems are integrated into the game.

## File Placement Instructions

### Step 1: Add Audio Files

Place your audio files in these directories under `app/src/main/res/raw/`:

```
sounds/
├── voice1/
│   ├── changecard.mp3
│   ├── checkup.mp3
│   ├── continue.mp3
│   ├── drawcard.mp3
│   ├── generalmarket.mp3
│   ├── givemecircle.mp3
│   ├── givemecross.mp3
│   ├── givemesquare.mp3
│   ├── givemestar.mp3
│   ├── givemetryangle.mp3
│   ├── holdon.mp3
│   ├── pause.mp3
│   ├── pickthree.mp3
│   ├── picktwo.mp3
│   ├── resume.mp3
│   ├── start.mp3
│   ├── suspension.mp3
│   ├── voicechanged.mp3
│   └── whot.mp3
├── voice2/ (same files)
└── voice3/ (same files)

# Plus these shared sounds (not in subdirectories):
start.mp3
drawcard.mp3
changecard.mp3
checkup.mp3
continue.mp3
holdon.mp3
pause.mp3
pickthree.mp3
picktwo.mp3
resume.mp3
suspension.mp3
generalmarket.mp3
whot.mp3
```

### Step 2: Add Card Skin Files

Place your card image files in `app/src/main/res/drawable/card_skins/`:

```
card_skins/
├── skin_default/
│   ├── skin_default_back.png
│   ├── skin_default_circle_1.png
│   ├── skin_default_circle_2.png
│   ├── ... (all 51 cards)
│   └── skin_default_whot_20.png
├── skin_classic/
│   ├── skin_classic_back.png
│   ├── ... (all 51 cards)
├── skin_premium/
│   ├── skin_premium_back.png
│   ├── ... (all 51 cards)
```

## How It Works Together

### User Settings Flow

```
User opens Settings Screen
    ↓
Selects Voice Pack (voice1, voice2, or voice3)
    ↓
AudioManager.setVoicePack() called
    ↓
AssetPreferences saves selection to SharedPreferences
    ↓
Next game uses new voice pack automatically
```

```
User opens Settings Screen
    ↓
Selects Card Skin (classic, default, or premium)
    ↓
CardSkinManager.setSkin() called
    ↓
AssetPreferences saves selection to SharedPreferences
    ↓
Next game displays cards in new skin
```

### Game Event Audio Flow

```
User plays card (e.g., Pick Two)
    ↓
GameViewModel.playCard() invoked
    ↓
announceCardPlay() called with card
    ↓
Determines appropriate SoundEvent (CARD_PICK_TWO)
    ↓
AudioManager.playSound(SoundEvent.CARD_PICK_TWO)
    ↓
AudioManager resolves resource ID based on current voice pack
    ↓
MediaPlayer streams audio file and plays
```

### Card Display Flow

```
GameScreen renders player's hand
    ↓
For each card (e.g., Circle 5):
    ↓
GameScreen calls cardSkinManager.getCardResourceId("circle_5")
    ↓
CardSkinManager checks current skin setting
    ↓
Constructs resource name: "skin_default_circle_5"
    ↓
Returns drawable resource ID
    ↓
Image composable loads and displays card
```

## Integration Points

### In GameScreen

```kotlin
// Display a card with current skin
Image(
    painter = painterResource(
        id = cardSkinManager.getCardResourceId("circle_5")
    ),
    contentDescription = "Circle 5"
)
```

### In GameViewModel

```kotlin
// Play sound when card is played
fun playCard(card: Card) {
    gameEngine.playCard(card)
    
    // Automatically plays appropriate sound based on card
    viewModelScope.launch {
        audioManager.playSound(determineSoundEvent(card))
    }
}
```

### In SettingsScreen

```kotlin
// User selects new voice pack
fun selectVoicePack(voicePack: VoicePack) {
    viewModelScope.launch {
        audioManager.setVoicePack(voicePack)
        assetPreferences.setVoicePack(voicePack)
    }
}

// User selects new card skin
fun selectCardSkin(cardSkin: CardSkin) {
    viewModelScope.launch {
        cardSkinManager.setSkin(cardSkin)
        assetPreferences.setCardSkin(cardSkin)
    }
}
```

## Key Classes

### AudioManager
- **Location**: `presentation/service/AudioManager.kt`
- **Purpose**: Plays sounds and manages voice packs
- **Main Methods**:
  - `playSound(SoundEvent)`: Play a single sound
  - `playSoundSequence(List<SoundEvent>)`: Play multiple sounds
  - `setVoicePack(VoicePack)`: Switch voice pack
  - `setAudioEnabled(Boolean)`: Toggle audio on/off

### CardSkinManager
- **Location**: `presentation/service/CardSkinManager.kt`
- **Purpose**: Manages card skins and resource loading
- **Main Methods**:
  - `setSkin(CardSkin)`: Switch card skin
  - `getCardResourceId(String)`: Get drawable ID for a card
  - `getCurrentSkin()`: Get active skin
  - `getAvailableSkins()`: List all skins

### AssetPreferences
- **Location**: `presentation/service/AssetPreferences.kt`
- **Purpose**: Persists user preferences to SharedPreferences
- **Main Methods**:
  - `setVoicePack(VoicePack)`: Save voice pack preference
  - `getVoicePack()`: Load voice pack preference
  - `setCardSkin(CardSkin)`: Save card skin preference
  - `getCardSkin()`: Load card skin preference

### SettingsViewModel
- **Location**: `presentation/screen/SettingsScreen.kt`
- **Purpose**: Manages settings UI state and user selections
- **Main Methods**:
  - `selectVoicePack(VoicePack)`: User selected a voice pack
  - `selectCardSkin(CardSkin)`: User selected a card skin
  - `setAudioEnabled(Boolean)`: Toggle master audio

### SettingsScreen
- **Location**: `presentation/screen/SettingsScreen.kt`
- **Purpose**: UI for audio and asset settings
- **Features**:
  - Audio toggle and volume control
  - Voice pack selection with descriptions
  - Card skin selection with descriptions
  - Premium indicator for premium skins

## Dependency Injection Setup

All services are injected via Hilt:

```kotlin
// In AssetModule.kt
@Module
@InstallIn(SingletonComponent::class)
object AssetModule {
    @Provides
    @Singleton
    fun provideAudioManager(context: Context): AudioManager = 
        AudioManager(context).apply {
            setVoicePack(AssetPreferences(context).getVoicePack())
            setAudioEnabled(AssetPreferences(context).isAudioEnabled())
        }
    
    // ... other providers
}
```

## Usage Examples

### Example 1: Playing a Sound in ViewModel

```kotlin
@HiltViewModel
class MyViewModel @Inject constructor(
    private val audioManager: AudioManager
) : ViewModel() {
    
    fun handleEvent() {
        viewModelScope.launch {
            audioManager.playSound(SoundEvent.GAME_START)
        }
    }
}
```

### Example 2: Loading a Card Image

```kotlin
@Composable
fun CardWidget(
    cardSkinManager: CardSkinManager = hiltViewModel()
) {
    val resourceId = cardSkinManager.getCardResourceId("circle_5")
    
    Image(
        painter = painterResource(id = resourceId),
        contentDescription = "Card"
    )
}
```

### Example 3: Switching Skins Programmatically

```kotlin
fun switchToClassicSkin(cardSkinManager: CardSkinManager) {
    cardSkinManager.setSkin(CardSkin.CLASSIC)
    // All subsequent card loads will use classic skin
}
```

## Testing Asset Integration

### Manual Testing Checklist

- [ ] Settings screen opens without crashing
- [ ] Voice pack dropdown shows 3 options
- [ ] Card skin dropdown shows 3 options  
- [ ] Selecting voice pack plays "voicechanged" sound
- [ ] Selecting card skin updates card display immediately
- [ ] Settings persist after app restart
- [ ] Game plays sounds for card events
- [ ] Audio toggle disables/enables all sounds
- [ ] Volume slider adjusts sound levels
- [ ] Premium skin shows premium badge

### Unit Test Examples

```kotlin
@Test
fun testAudioManagerInitialization() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val audioManager = AudioManager(context)
    assertTrue(audioManager.isAudioEnabled())
}

@Test
fun testCardSkinSwitching() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val skinManager = CardSkinManager(context)
    
    skinManager.setSkin(CardSkin.CLASSIC)
    assertEquals(CardSkin.CLASSIC, skinManager.getCurrentSkin())
    
    skinManager.setSkin(CardSkin.PREMIUM)
    assertEquals(CardSkin.PREMIUM, skinManager.getCurrentSkin())
}

@Test
fun testPreferencesPersistence() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val prefs = AssetPreferences(context)
    
    prefs.setVoicePack(VoicePack.VOICE_2)
    assertEquals(VoicePack.VOICE_2, prefs.getVoicePack())
    
    prefs.setCardSkin(CardSkin.PREMIUM)
    assertEquals(CardSkin.PREMIUM, prefs.getCardSkin())
}
```

## Common Issues & Solutions

### Issue: Sounds not playing in voice pack
**Solution**: Ensure audio files are named exactly as expected:
- For voice-specific: `{eventname}_voice{number}.mp3`
- For shared: `{eventname}.mp3`
- All lowercase with underscores

### Issue: Card images not displaying
**Solution**: Check resource naming:
- Must start with `skin_{skinname}_`
- Must be PNG format
- File name cannot have spaces
- Example: `skin_default_circle_5.png` ✓

### Issue: Settings don't persist
**Solution**: Verify AssetPreferences is being used:
- Called from SettingsViewModel
- Called from AssetModule during initialization
- SharedPreferences file exists in app data

### Issue: Null pointer when accessing AudioManager
**Solution**: Ensure proper Hilt injection:
- Class must be annotated with `@HiltViewModel`
- Inject with `@Inject constructor`
- Only in Hilt-managed components (ViewModels, Activities, Fragments)

## Performance Notes

- **Audio**: Streamed (not loaded into memory) - efficient for large files
- **Cards**: Cached by Android drawable system - efficient rendering
- **Preferences**: SharedPreferences is optimized for small data - instant access
- **Voice Switching**: Minimal overhead (< 5ms preference save)
- **Skin Switching**: No reload needed (resource IDs resolved on-demand)

## Next Steps

1. **Place your audio and card files** in the respective directories
2. **Test in Settings screen** that all options appear
3. **Test in Game screen** that cards display and sounds play
4. **Add custom voice packs** by creating new VoicePack enums
5. **Add custom card skins** by creating new CardSkin enums and directories
