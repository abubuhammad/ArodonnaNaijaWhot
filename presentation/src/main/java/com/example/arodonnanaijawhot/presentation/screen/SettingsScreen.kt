package com.example.arodonnanaijawhot.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.arodonnanaijawhot.presentation.model.CardSkin
import com.example.arodonnanaijawhot.presentation.model.VoicePack
import com.example.arodonnanaijawhot.presentation.service.AssetPreferences
import com.example.arodonnanaijawhot.presentation.service.AudioManager
import com.example.arodonnanaijawhot.presentation.service.CardSkinManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

/**
 * ViewModel for managing settings including audio and card skin preferences
 */
@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val assetPreferences: AssetPreferences,
    private val audioManager: AudioManager,
    private val cardSkinManager: CardSkinManager
) : ViewModel() {
    
    private val _selectedVoicePack = MutableStateFlow(assetPreferences.getVoicePack())
    val selectedVoicePack: StateFlow<VoicePack> = _selectedVoicePack
    
    private val _selectedCardSkin = MutableStateFlow(assetPreferences.getCardSkin())
    val selectedCardSkin: StateFlow<CardSkin> = _selectedCardSkin
    
    private val _audioEnabled = MutableStateFlow(assetPreferences.isAudioEnabled())
    val audioEnabled: StateFlow<Boolean> = _audioEnabled
    
    private val _voiceAnnouncementsEnabled = MutableStateFlow(assetPreferences.isVoiceAnnouncementsEnabled())
    val voiceAnnouncementsEnabled: StateFlow<Boolean> = _voiceAnnouncementsEnabled
    
    private val _soundEffectsVolume = MutableStateFlow(assetPreferences.getSoundEffectsVolume().toFloat())
    val soundEffectsVolume: StateFlow<Float> = _soundEffectsVolume
    
    private val _availableVoicePacks = MutableStateFlow<List<VoicePack>>(VoicePack.values().toList())
    val availableVoicePacks: StateFlow<List<VoicePack>> = _availableVoicePacks
    
    private val _availableCardSkins = MutableStateFlow<List<CardSkin>>(CardSkin.values().toList())
    val availableCardSkins: StateFlow<List<CardSkin>> = _availableCardSkins
    
    fun selectVoicePack(voicePack: VoicePack) {
        viewModelScope.launch {
            _selectedVoicePack.value = voicePack
            assetPreferences.setVoicePack(voicePack)
            audioManager.setVoicePack(voicePack)
            Timber.d("Voice pack selected: ${voicePack.displayName}")
        }
    }
    
    fun selectCardSkin(cardSkin: CardSkin) {
        viewModelScope.launch {
            _selectedCardSkin.value = cardSkin
            assetPreferences.setCardSkin(cardSkin)
            cardSkinManager.setSkin(cardSkin)
            Timber.d("Card skin selected: ${cardSkin.displayName}")
        }
    }
    
    fun setAudioEnabled(enabled: Boolean) {
        viewModelScope.launch {
            _audioEnabled.value = enabled
            assetPreferences.setAudioEnabled(enabled)
            audioManager.setAudioEnabled(enabled)
        }
    }
    
    fun setVoiceAnnouncementsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            _voiceAnnouncementsEnabled.value = enabled
            assetPreferences.setVoiceAnnouncementsEnabled(enabled)
        }
    }
    
    fun setSoundEffectsVolume(volume: Float) {
        viewModelScope.launch {
            _soundEffectsVolume.value = volume
            assetPreferences.setSoundEffectsVolume(volume.toInt())
        }
    }
}

/**
 * Settings screen with audio and card skin configuration
 */
@Composable
fun SettingsScreen(
    onBackClick: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val selectedVoicePack by viewModel.selectedVoicePack.collectAsState()
    val selectedCardSkin by viewModel.selectedCardSkin.collectAsState()
    val audioEnabled by viewModel.audioEnabled.collectAsState()
    val voiceAnnouncementsEnabled by viewModel.voiceAnnouncementsEnabled.collectAsState()
    val soundEffectsVolume by viewModel.soundEffectsVolume.collectAsState()
    val availableVoicePacks by viewModel.availableVoicePacks.collectAsState()
    val availableCardSkins by viewModel.availableCardSkins.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Audio Settings Section
            AudioSettingsSection(
                audioEnabled = audioEnabled,
                voiceAnnouncementsEnabled = voiceAnnouncementsEnabled,
                soundEffectsVolume = soundEffectsVolume,
                onAudioEnabledChange = { viewModel.setAudioEnabled(it) },
                onVoiceAnnouncementsChange = { viewModel.setVoiceAnnouncementsEnabled(it) },
                onVolumeChange = { viewModel.setSoundEffectsVolume(it) }
            )
            
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            
            // Voice Pack Selection Section
            VoicePackSelectionSection(
                availableVoicePacks = availableVoicePacks,
                selectedVoicePack = selectedVoicePack,
                onVoicePackSelected = { viewModel.selectVoicePack(it) }
            )
            
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            
            // Card Skin Selection Section
            CardSkinSelectionSection(
                availableCardSkins = availableCardSkins,
                selectedCardSkin = selectedCardSkin,
                onCardSkinSelected = { viewModel.selectCardSkin(it) }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun AudioSettingsSection(
    audioEnabled: Boolean,
    voiceAnnouncementsEnabled: Boolean,
    soundEffectsVolume: Float,
    onAudioEnabledChange: (Boolean) -> Unit,
    onVoiceAnnouncementsChange: (Boolean) -> Unit,
    onVolumeChange: (Float) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Audio Settings",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        // Master Audio Toggle
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onAudioEnabledChange(!audioEnabled) },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Master Audio")
            Switch(
                checked = audioEnabled,
                onCheckedChange = { onAudioEnabledChange(it) }
            )
        }
        
        // Voice Announcements Toggle (only if audio enabled)
        if (audioEnabled) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onVoiceAnnouncementsChange(!voiceAnnouncementsEnabled) },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Voice Announcements")
                Switch(
                    checked = voiceAnnouncementsEnabled,
                    onCheckedChange = { onVoiceAnnouncementsChange(it) }
                )
            }
            
            // Volume Slider
            Column(modifier = Modifier.fillMaxWidth()) {
                Text("Sound Effects Volume: ${soundEffectsVolume.toInt()}%", fontSize = 12.sp)
                Slider(
                    value = soundEffectsVolume,
                    onValueChange = { onVolumeChange(it) },
                    valueRange = 0f..100f,
                    steps = 19,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun VoicePackSelectionSection(
    availableVoicePacks: List<VoicePack>,
    selectedVoicePack: VoicePack,
    onVoicePackSelected: (VoicePack) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Voice Packs",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
        
        availableVoicePacks.forEach { voicePack ->
            VoicePackCard(
                voicePack = voicePack,
                isSelected = selectedVoicePack == voicePack,
                onSelect = { onVoicePackSelected(voicePack) }
            )
        }
    }
}

@Composable
private fun VoicePackCard(
    voicePack: VoicePack,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(
                selected = isSelected,
                onClick = onSelect
            ),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = if (isSelected) {
            CardDefaults.outlinedCardBorder().copy(width = 2.dp)
        } else {
            CardDefaults.outlinedCardBorder()
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = voicePack.displayName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = voicePack.description,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Selected",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun CardSkinSelectionSection(
    availableCardSkins: List<CardSkin>,
    selectedCardSkin: CardSkin,
    onCardSkinSelected: (CardSkin) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Card Skins",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
        
        availableCardSkins.forEach { cardSkin ->
            CardSkinOptionCard(
                cardSkin = cardSkin,
                isSelected = selectedCardSkin == cardSkin,
                onSelect = { onCardSkinSelected(cardSkin) }
            )
        }
    }
}

@Composable
private fun CardSkinOptionCard(
    cardSkin: CardSkin,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(
                selected = isSelected,
                onClick = onSelect
            ),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = if (isSelected) {
            CardDefaults.outlinedCardBorder().copy(width = 2.dp)
        } else {
            CardDefaults.outlinedCardBorder()
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = cardSkin.displayName,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    if (cardSkin.isPremium) {
                        Surface(
                            color = Color.Yellow,
                            shape = RoundedCornerShape(4.dp),
                            modifier = Modifier.padding(start = 4.dp)
                        ) {
                            Text(
                                text = "PREMIUM",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(4.dp, 2.dp),
                                color = Color.Black
                            )
                        }
                    }
                }
                Text(
                    text = cardSkin.description,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Selected",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
