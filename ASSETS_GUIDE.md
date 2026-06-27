# Assets Management Guide

This guide explains how to manage card skins and audio assets in the Arodon Naija Whot game.

## Directory Structure

### Audio Assets
```
app/src/main/res/raw/
└── sounds/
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
    ├── voice2/
    │   ├── (same files as voice1)
    └── voice3/
        └── (same files as voice1)

Additional sounds (shared across all voices):
├── start.mp3
├── drawcard.mp3
├── changecard.mp3
├── checkup.mp3
├── continue.mp3
├── holdon.mp3
├── pause.mp3
├── pickthree.mp3
├── picktwo.mp3
├── resume.mp3
├── suspension.mp3
├── generalmarket.mp3
└── whot.mp3
```

### Card Assets
```
app/src/main/res/drawable/
└── card_skins/
    ├── skin_default/
    │   ├── back.png
    │   ├── circle_1.png through circle_14.png
    │   ├── cross_1.png, cross_2.png, cross_3.png, cross_5.png, cross_7.png, 
    │   │   cross_10.png, cross_11.png, cross_13.png, cross_14.png
    │   ├── square_1.png, square_2.png, square_3.png, square_5.png, square_7.png,
    │   │   square_10.png, square_11.png, square_13.png, square_14.png
    │   ├── star_1.png through star_14.png (except 6, 9, 12)
    │   ├── triangle_1.png through triangle_14.png (except 6, 9)
    │   └── whot_20.png
    ├── skin_classic/
    │   └── (same structure as skin_default)
    └── skin_premium/
        └── (same structure as skin_default)
```

## Voice Packs

The game supports three voice packs:

### Available Voice Packs
1. **VOICE_1** - Default voice announcements
2. **VOICE_2** - Alternative voice announcements  
3. **VOICE_3** - Premium voice announcements

### Switching Voice Packs

Users can change the voice pack through the Settings screen:

```kotlin
// From SettingsScreen
fun selectVoicePack(voicePack: VoicePack) {
    viewModelScope.launch {
        audioManager.setVoicePack(voicePack)
        assetPreferences.setVoicePack(voicePack)
    }
}
```

The selection is automatically persisted using `AssetPreferences`.

## Card Skins

The game supports three card skin designs:

### Available Card Skins
1. **DEFAULT** - Modern minimalist design
2. **CLASSIC** - Traditional card design
3. **PREMIUM** - Luxury card design with special effects (premium feature)

### Switching Card Skins

Users can change the card skin through the Settings screen:

```kotlin
// From SettingsScreen
fun selectCardSkin(cardSkin: CardSkin) {
    viewModelScope.launch {
        cardSkinManager.setSkin(cardSkin)
        assetPreferences.setCardSkin(cardSkin)
    }
}
```

The selection is automatically persisted using `AssetPreferences`.

## Audio Management

### Sound Events

All game sounds are triggered through `SoundEvent` enum:

```kotlin
enum class SoundEvent {
    GAME_START,
    DRAW_CARD,
    CHANGE_CARD,
    PLAY_CARD,
    
    // Demand sounds
    DEMAND_CIRCLE,
    DEMAND_CROSS,
    DEMAND_SQUARE,
    DEMAND_STAR,
    DEMAND_TRIANGLE,
    
    // Special card sounds
    CARD_PICK_TWO,
    CARD_PICK_THREE,
    CARD_SUSPEND,
    CARD_WHOT,
    CARD_GENERAL_MARKET,
    
    // Player action sounds
    PLAYER_GIVE_ME_CIRCLE,
    PLAYER_HOLD_ON,
    PLAYER_CONTINUE,
    PLAYER_CHECK_UP,
    
    // Game state sounds
    GAME_PAUSE,
    GAME_RESUME,
    VOICE_CHANGED
}
```

### Playing Sounds

Audio is managed through the `AudioManager` service, which is injected via Hilt:

```kotlin
// In GameViewModel
@HiltViewModel
class GameViewModel @Inject constructor(
    private val audioManager: AudioManager,
    private val cardSkinManager: CardSkinManager
) : ViewModel() {
    
    private fun announceCardPlay(card: Card) {
        viewModelScope.launch {
            audioManager.playSound(SoundEvent.CARD_PICK_TWO)
        }
    }
}
```

### Audio Controls

Users can control audio through Settings:

```kotlin
// Toggle master audio
audioManager.setAudioEnabled(enabled)

// Toggle voice announcements  
settingsViewModel.setVoiceAnnouncementsEnabled(enabled)

// Adjust volume
settingsViewModel.setSoundEffectsVolume(volume) // 0-100
```

### Playing Sound Sequences

For multiple sounds in sequence:

```kotlin
val sounds = listOf(
    SoundEvent.CARD_PICK_TWO,
    SoundEvent.PLAYER_HOLD_ON,
    SoundEvent.GAME_RESUME
)
audioManager.playSoundSequence(sounds)
```

## Asset Preferences

User preferences are persisted in SharedPreferences:

```kotlin
class AssetPreferences(context: Context) {
    // Voice pack selection
    fun setVoicePack(voicePack: VoicePack)
    fun getVoicePack(): VoicePack
    
    // Card skin selection
    fun setCardSkin(cardSkin: CardSkin)
    fun getCardSkin(): CardSkin
    
    // Audio settings
    fun setAudioEnabled(enabled: Boolean)
    fun isAudioEnabled(): Boolean
    
    fun setVoiceAnnouncementsEnabled(enabled: Boolean)
    fun isVoiceAnnouncementsEnabled(): Boolean
    
    // Volume control
    fun setSoundEffectsVolume(volume: Int)
    fun getSoundEffectsVolume(): Int
    
    fun setMusicVolume(volume: Int)
    fun getMusicVolume(): Int
}
```

## Adding New Assets

### Adding a New Voice Pack

1. Create new directory: `app/src/main/res/raw/sounds/voice4/`
2. Add all sound files to the directory
3. Update `VoicePack` enum:

```kotlin
enum class VoicePack(
    val displayName: String,
    val resourceName: String,
    val description: String
) {
    // ... existing packs
    VOICE_4(
        displayName = "Voice Pack 4",
        resourceName = "voice4",
        description = "New voice announcements"
    )
}
```

### Adding a New Card Skin

1. Create new directory: `app/src/main/res/drawable/card_skins/skin_newname/`
2. Add all card PNG files to the directory
3. Update `CardSkin` enum:

```kotlin
enum class CardSkin(
    val displayName: String,
    val resourceFolder: String,
    val description: String,
    val isPremium: Boolean = false
) {
    // ... existing skins
    NEW_SKIN(
        displayName = "New Skin",
        resourceFolder = "skin_newname",
        description = "New card design",
        isPremium = true
    )
}
```

## Asset Resource Naming Conventions

### Sound Files
- Voice-specific sounds: `{soundname}_voice{number}.mp3`
- Shared sounds: `{soundname}.mp3`
- Examples:
  - `givemecircle_voice1.mp3`
  - `start.mp3`
  - `pickthree_voice2.mp3`

### Card Files
- Card images: `skin_{name}_{carddesignation}.png`
- Examples:
  - `skin_default_circle_5.png`
  - `skin_premium_back.png`
  - `skin_classic_whot_20.png`

## Dependency Injection

Assets are injected as Singleton components via Hilt:

```kotlin
@Module
@InstallIn(SingletonComponent::class)
object AssetModule {
    @Provides
    @Singleton
    fun provideAudioManager(context: Context): AudioManager = AudioManager(context)
    
    @Provides
    @Singleton
    fun provideCardSkinManager(context: Context): CardSkinManager = CardSkinManager(context)
    
    @Provides
    @Singleton
    fun provideAssetPreferences(context: Context): AssetPreferences = AssetPreferences(context)
}
```

## Usage Examples

### Complete Game with Audio and Skins

```kotlin
@HiltViewModel
class GameViewModel @Inject constructor(
    private val audioManager: AudioManager,
    private val cardSkinManager: CardSkinManager
) : ViewModel() {
    
    fun playCard(card: Card) {
        // Play visual animation with current skin
        val skinResourceId = cardSkinManager.getCardResourceId("circle_5")
        
        // Play sound effect
        viewModelScope.launch {
            audioManager.playSound(SoundEvent.PLAY_CARD)
        }
        
        // Rest of game logic...
    }
}
```

### Settings Screen Integration

```kotlin
@Composable
fun SettingsScreen(
    onBackClick: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val selectedVoicePack by viewModel.selectedVoicePack.collectAsState()
    val selectedCardSkin by viewModel.selectedCardSkin.collectAsState()
    
    VoicePackSelectionSection(
        availableVoicePacks = viewModel.availableVoicePacks,
        selectedVoicePack = selectedVoicePack,
        onVoicePackSelected = { viewModel.selectVoicePack(it) }
    )
    
    CardSkinSelectionSection(
        availableCardSkins = viewModel.availableCardSkins,
        selectedCardSkin = selectedCardSkin,
        onCardSkinSelected = { viewModel.selectCardSkin(it) }
    )
}
```

## Performance Considerations

- **Audio**: Files are streamed using MediaPlayer (not loaded into memory)
- **Card Skins**: PNG files are efficiently cached by Android's drawable system
- **Preferences**: SharedPreferences is fast for read-heavy workloads
- **Voice Switching**: Minimal impact (preference save + in-memory state update)
- **Skin Switching**: Immediate with no reload (resource IDs are resolved on-demand)

## Testing Assets

### Unit Tests for AudioManager
```kotlin
@Test
fun testPlaySound() {
    val audioManager = AudioManager(context)
    audioManager.playSound(SoundEvent.GAME_START)
    // Assert sound was triggered
}
```

### Unit Tests for CardSkinManager
```kotlin
@Test
fun testCardResourceId() {
    val skinManager = CardSkinManager(context)
    skinManager.setSkin(CardSkin.DEFAULT)
    val resourceId = skinManager.getCardResourceId("circle_5")
    assertNotEquals(0, resourceId)
}
```

## Troubleshooting

### Sound Not Playing
1. Check `isAudioEnabled()` returns true
2. Verify sound file exists in correct voice pack directory
3. Confirm file naming follows convention (lowercase, underscores)
4. Check logcat for resource not found errors

### Card Not Displaying
1. Ensure file is in correct skin directory
2. Verify PNG filename matches resource naming pattern
3. Check current skin is correctly set via `CardSkinManager.setSkin()`
4. Verify drawable resource ID is not 0

### Preferences Not Persisting
1. Check `AssetPreferences` is singleton-scoped
2. Verify `SharedPreferences` mode is `Context.MODE_PRIVATE`
3. Confirm preference keys are being used consistently
4. Check app has appropriate permissions in manifest

## Future Enhancements

- [ ] Local sound caching for faster playback
- [ ] Animated card skin transitions
- [ ] Custom voice pack upload
- [ ] Per-event volume control
- [ ] Background music support
- [ ] 3D card rendering
- [ ] Haptic feedback for card plays
- [ ] Accessibility text-to-speech fallback
