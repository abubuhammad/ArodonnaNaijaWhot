package com.example.arodonnanaijawhot.presentation.screen.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Main menu screen with game mode selection.
 */
@Composable
fun MainMenuScreen(
    modifier: Modifier = Modifier,
    onCasualPlayClick: () -> Unit = {},
    onStakingClick: () -> Unit = {},
    onTournamentClick: () -> Unit = {},
    onWalletClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF1976D2),
                        Color(0xFF1565C0),
                    )
                )
            )
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        // Title
        Text(
            "Arodonna Naija Whot",
            fontSize = 40.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White,
            textAlign = TextAlign.Center,
        )

        Text(
            "The Card Game",
            fontSize = 18.sp,
            color = Color.White.copy(alpha = 0.7f),
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Game Mode Buttons
        MenuButton(
            text = "🎮 Casual Play",
            description = "Play for fun, no stakes",
            onClick = onCasualPlayClick,
        )

        Spacer(modifier = Modifier.height(16.dp))

        MenuButton(
            text = "💰 2-Player Staking",
            description = "Play with real money",
            onClick = onStakingClick,
        )

        Spacer(modifier = Modifier.height(16.dp))

        MenuButton(
            text = "🏆 Tournament",
            description = "Compete for the title",
            onClick = onTournamentClick,
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Bottom Buttons
        Button(
            onClick = onWalletClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White.copy(alpha = 0.2f),
            ),
        ) {
            Text("💳 Wallet", color = Color.White)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onSettingsClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White.copy(alpha = 0.2f),
            ),
        ) {
            Text("⚙️ Settings", color = Color.White)
        }
    }
}

@Composable
fun MenuButton(
    text: String,
    description: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.White,
        ),
    ) {
        Column(
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1565C0),
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                description,
                fontSize = 12.sp,
                color = Color.Gray,
            )
        }
    }
}
