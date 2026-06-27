package com.example.arodonnanaijawhot.presentation.screen

import android.app.Activity
import android.content.pm.ActivityInfo
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.arodonnanaijawhot.gameengine.GameState
import com.example.arodonnanaijawhot.gameengine.model.Card
import com.example.arodonnanaijawhot.gameengine.model.CardSuit
import com.example.arodonnanaijawhot.presentation.viewmodel.GameViewModel

/**
 * Main game screen for Nigerian Whot.
 * Landscape-only layout matching the traditional "wooden table" design.
 */
@Composable
fun GameScreen(
    viewModel: GameViewModel,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    
    // Force Landscape Orientation
    DisposableEffect(Unit) {
        val activity = context as? Activity
        val originalOrientation = activity?.requestedOrientation
        activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        onDispose {
            activity?.requestedOrientation = originalOrientation ?: ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
        }
    }

    val gameState by viewModel.gameStateFlow.collectAsState()
    val playerHand by viewModel.currentPlayerHandFlow.collectAsState()
    val gameMessage by viewModel.gameMessageFlow.collectAsState()
    val gameOver by viewModel.gameOverFlow.collectAsState()

    var selectedCard by remember { mutableStateOf<Card?>(null) }
    var showSuitSelector by remember { mutableStateOf(false) }

    if (gameState == null) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Loading game...", color = Color.White)
        }
        return
    }

    val state = gameState!!
    val isPlayerTurn = !state.currentPlayer.isAI && state.gameActive

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF5D4037)) // Wooden table brown
    ) {
        // Table Background Pattern
        // Image(painter = painterResource(id = R.drawable.table_wood), contentDescription = null, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.FillBounds)

        // Top UI: Menu and Settings
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = { /* Menu */ }) {
                Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
            }
            IconButton(onClick = { /* Settings */ }) {
                Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color.White)
            }
        }

        // Center: Opponents (at the top)
        OpponentsTopSection(
            opponents = state.players.filter { it.isAI },
            currentPlayerId = state.currentPlayer.id,
            viewModel = viewModel,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 20.dp)
        )

        // Middle Section: Market and Call Card
        Row(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth(0.85f),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Market (Draw Pile)
            MarketPile(
                count = 39, // Placeholder count
                viewModel = viewModel,
                isMyTurn = isPlayerTurn,
                onClick = { if (isPlayerTurn) viewModel.drawFromMarket() }
            )

            // Turn Indicator Text
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (isPlayerTurn) {
                    Text(
                        "Your turn",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                }
                if (state.demandedSuit != null) {
                    Text(
                        "Give me ${state.demandedSuit!!.displayName}",
                        color = Color.Yellow,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // Call Card (Discard Pile)
            CallCard(
                card = state.callCard,
                viewModel = viewModel
            )
        }

        // Bottom Section: Player Stats and Hand
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Column {
                Text("Rank: 0", color = Color.White, fontSize = 14.sp)
                Text("Wins: 0", color = Color.White, fontSize = 14.sp)
            }
        }

        // Player's Hand (Overlapping Cards)
        PlayerHandRow(
            hand = playerHand,
            selectedCard = selectedCard,
            onCardClick = { card ->
                if (selectedCard == card) {
                    if (card.number == 20) {
                        showSuitSelector = true
                    } else {
                        viewModel.playCard(card)
                        selectedCard = null
                    }
                } else {
                    selectedCard = card
                }
            },
            viewModel = viewModel,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 10.dp)
        )

        // Action Buttons (Refresh/Draw)
        IconButton(
            onClick = { viewModel.drawFromMarket() },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .size(64.dp)
                .clip(CircleShape)
                .background(Color.Yellow.copy(alpha = 0.8f))
        ) {
            Icon(Icons.Default.Refresh, contentDescription = "Draw", tint = Color.Black)
        }

        // Suit Selector Overlay
        if (showSuitSelector) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .clickable { showSuitSelector = false },
                contentAlignment = Alignment.Center
            ) {
                WhotSuitSelector(
                    onSuitSelected = { suit ->
                        viewModel.playCard(selectedCard!!, suit)
                        selectedCard = null
                        showSuitSelector = false
                    }
                )
            }
        }

        // Game Over Overlay
        if (gameOver) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.7f)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Game Over!", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { viewModel.startNewRound() }) {
                        Text("New Round")
                    }
                }
            }
        }
    }
}

@Composable
fun OpponentsTopSection(
    opponents: List<com.example.arodonnanaijawhot.gameengine.model.Player>,
    currentPlayerId: String,
    viewModel: GameViewModel,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        opponents.forEach { opponent ->
            val isCurrent = opponent.id == currentPlayerId
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(contentAlignment = Alignment.Center) {
                    // Card Back representing hand
                    val backResId = viewModel.getCardBackResource()
                    if (backResId != 0) {
                        Image(
                            painter = painterResource(id = backResId),
                            contentDescription = null,
                            modifier = Modifier
                                .size(50.dp, 75.dp)
                                .border(
                                    width = if (isCurrent) 2.dp else 0.dp,
                                    color = if (isCurrent) Color.Yellow else Color.Transparent,
                                    shape = RoundedCornerShape(4.dp)
                                )
                        )
                    } else {
                        // Fallback
                        Box(
                            modifier = Modifier
                                .size(50.dp, 75.dp)
                                .background(Color.Blue, RoundedCornerShape(4.dp))
                                .border(
                                    width = if (isCurrent) 2.dp else 0.dp,
                                    color = if (isCurrent) Color.Yellow else Color.Transparent,
                                    shape = RoundedCornerShape(4.dp)
                                )
                        )
                    }
                    // Card count badge
                    Box(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .background(Color.Black.copy(alpha = 0.6f), CircleShape)
                            .padding(4.dp)
                    ) {
                        Text(
                            opponent.handSize().toString(),
                            color = Color.Yellow,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Text(opponent.name, color = Color.White, fontSize = 10.sp)
            }
        }
    }
}

@Composable
fun MarketPile(
    count: Int,
    viewModel: GameViewModel,
    isMyTurn: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(80.dp, 120.dp)
            .clickable(enabled = isMyTurn, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        val backResId = viewModel.getCardBackResource()
        // Stacked cards effect
        repeat(3) { i ->
            if (backResId != 0) {
                Image(
                    painter = painterResource(id = backResId),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .offset(x = (i * 2).dp, y = (i * 2).dp)
                        .zIndex(-i.toFloat())
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .offset(x = (i * 2).dp, y = (i * 2).dp)
                        .background(Color.Blue, RoundedCornerShape(8.dp))
                        .zIndex(-i.toFloat())
                )
            }
        }
        
        // Count badge
        Box(
            modifier = Modifier
                .background(Color.Black.copy(alpha = 0.6f), CircleShape)
                .padding(6.dp)
        ) {
            Text(
                count.toString(),
                color = Color.Yellow,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun CallCard(
    card: Card?,
    viewModel: GameViewModel
) {
    Box(modifier = Modifier.size(80.dp, 120.dp)) {
        if (card != null) {
            val resId = viewModel.getCardResource(card)
            if (resId != 0) {
                Image(
                    painter = painterResource(id = resId),
                    contentDescription = "Call Card",
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                // Fallback to stylized box
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.White, RoundedCornerShape(8.dp))
                        .border(1.dp, Color.Black, RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(card.suit.symbol, fontSize = 24.sp)
                        Text(card.number.toString(), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .border(2.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
            )
        }
    }
}

@Composable
fun PlayerHandRow(
    hand: List<Card>,
    selectedCard: Card?,
    onCardClick: (Card) -> Unit,
    viewModel: GameViewModel,
    modifier: Modifier = Modifier
) {
    val cardWidth = 80.dp
    val cardHeight = 120.dp
    val spacing = 8.dp 
    
    LazyRow(
        modifier = modifier
            .fillMaxWidth()
            .height(cardHeight + 50.dp),
        horizontalArrangement = Arrangement.spacedBy(spacing, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.Bottom,
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 40.dp)
    ) {
        items(hand) { card ->
            val isSelected = card == selectedCard
            val yOffset = if (isSelected) (-30).dp else 0.dp
            
            Box(
                modifier = Modifier
                    .size(cardWidth, cardHeight + 30.dp)
                    .zIndex(if (isSelected) 100f else 0f),
                contentAlignment = Alignment.BottomCenter
            ) {
                Box(
                    modifier = Modifier
                        .offset(y = yOffset)
                        .size(cardWidth, cardHeight)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onCardClick(card) }
                ) {
                    val resId = viewModel.getCardResource(card)
                    if (resId != 0) {
                        Image(
                            painter = painterResource(id = resId),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxSize()
                                .border(
                                    width = if (isSelected) 3.dp else 0.dp,
                                    color = if (isSelected) Color.Yellow else Color.Transparent,
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            contentScale = ContentScale.Fit
                        )
                    } else {
                        // Fallback
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.White)
                                .border(
                                    width = if (isSelected) 3.dp else 1.dp,
                                    color = if (isSelected) Color.Yellow else Color.Black,
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(card.suit.symbol, fontSize = 24.sp)
                                Text(card.number.toString(), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun WhotSuitSelector(
    onSuitSelected: (CardSuit) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .padding(16.dp)
            .background(Color.Black.copy(alpha = 0.8f), RoundedCornerShape(12.dp))
            .padding(16.dp),
    ) {
        Text(
            "Select a suit to demand:",
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            listOf(
                CardSuit.CIRCLE,
                CardSuit.TRIANGLE,
                CardSuit.CROSS,
                CardSuit.SQUARE,
                CardSuit.STAR,
            ).forEach { suit ->
                Button(
                    onClick = { onSuitSelected(suit) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(suit.symbol, fontSize = 20.sp)
                }
            }
        }
    }
}
