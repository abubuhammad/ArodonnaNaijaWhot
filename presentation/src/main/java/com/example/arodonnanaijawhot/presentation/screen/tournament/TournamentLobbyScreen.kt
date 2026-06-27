package com.example.arodonnanaijawhot.presentation.screen.tournament

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.arodonnanaijawhot.domain.model.Tournament
import com.example.arodonnanaijawhot.presentation.viewmodel.TournamentViewModel

/**
 * Tournament Lobby Screen - Join/Create tournaments and view leaderboard.
 */
@Composable
fun TournamentLobbyScreen(
    viewModel: TournamentViewModel,
    onTournamentSelected: (Tournament) -> Unit,
    onNavigateBack: () -> Unit,
) {
    val tournament by viewModel.tournamentFlow.collectAsState()
    val tournaments by viewModel.tournamentListFlow.collectAsState()
    val loading by viewModel.loadingFlow.collectAsState()
    val errorMessage by viewModel.errorMessageFlow.collectAsState()

    var showCreateDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.fetchTournaments()
    }

    if (showCreateDialog) {
        CreateTournamentDialog(
            onConfirm = { name, players, rounds, fee ->
                viewModel.createTournament(name, players, rounds, fee)
                showCreateDialog = false
            },
            onDismiss = { showCreateDialog = false },
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                "Tournament Lobby",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
            )

            OutlinedButton(onClick = onNavigateBack) {
                Text("Back")
            }
        }

        if (errorMessage.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
            ) {
                Text(
                    errorMessage,
                    modifier = Modifier.padding(12.dp),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }

        if (tournament != null) {
            // Tournament Details View
            TournamentDetailsView(
                tournament = tournament!!,
                onStartGame = { onTournamentSelected(tournament!!) },
                onNextRound = { viewModel.nextRound() },
                onBack = {
                    viewModel.clearTournament()
                },
            )
        } else {
            // Tournament List View
            if (loading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator()
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(tournaments) { tourn ->
                        TournamentCard(
                            tournament = tourn,
                            onJoin = { viewModel.joinTournament(tourn.id, "You") },
                        )
                    }
                }

                // Create Button
                Button(
                    onClick = { showCreateDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                ) {
                    Text("Create Tournament")
                }
            }
        }
    }
}

/**
 * Tournament Card for list view.
 */
@Composable
private fun TournamentCard(
    tournament: Tournament,
    onJoin: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text(
                        tournament.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        "Entry: ₦${tournament.entryFee}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                Button(
                    onClick = onJoin,
                    modifier = Modifier,
                ) {
                    Text("Join")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                InfoChip("Players: ${tournament.players.size}")
                InfoChip("Round: ${tournament.currentRound}/${tournament.roundsPerPlayer}")
                InfoChip(if (tournament.isActive) "Active" else "Completed")
            }
        }
    }
}

/**
 * Info chip component.
 */
@Composable
private fun InfoChip(
    text: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(8.dp),
            )
            .padding(horizontal = 8.dp, vertical = 4.dp),
    ) {
        Text(
            text,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    }
}

/**
 * Tournament Details View - Shows current tournament state.
 */
@Composable
private fun TournamentDetailsView(
    tournament: Tournament,
    onStartGame: () -> Unit,
    onNextRound: () -> Unit,
    onBack: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Tournament Info Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
            ),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
            ) {
                Text(
                    tournament.name,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    "Round ${tournament.currentRound} of ${tournament.roundsPerPlayer}",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 8.dp),
                )
            }
        }

        // Leaderboard
        Text(
            "Leaderboard (Cumulative Scores)",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 8.dp),
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(
                tournament.players.sortedBy { player ->
                    tournament.roundScores[player.id] ?: Int.MAX_VALUE
                },
            ) { player ->
                LeaderboardRow(
                    rank = tournament.players.sortedBy { p ->
                        tournament.roundScores[p.id] ?: Int.MAX_VALUE
                    }.indexOf(player) + 1,
                    playerName = player.name,
                    score = tournament.roundScores[player.id] ?: 0,
                )
            }
        }

        // Action Buttons
        if (tournament.isActive) {
            Button(
                onClick = onStartGame,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Start Round ${tournament.currentRound}")
            }

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Back to Lobby")
            }
        } else {
            // Tournament Complete
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.tertiary,
                        shape = RoundedCornerShape(8.dp),
                    ),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        "🏆 Tournament Complete!",
                        style = MaterialTheme.typography.headlineSmall,
                    )
                    Text(
                        "Winner: ${tournament.players.sortedBy { p -> tournament.roundScores[p.id] ?: Int.MAX_VALUE }.firstOrNull()?.name ?: "Unknown"}",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(top = 8.dp),
                    )
                }
            }

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Back to Lobby")
            }
        }
    }
}

/**
 * Leaderboard row component.
 */
@Composable
private fun LeaderboardRow(
    rank: Int,
    playerName: String,
    score: Int,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = when (rank) {
                    1 -> Color(0xFFFFD700).copy(alpha = 0.2f)
                    2 -> Color(0xFFC0C0C0).copy(alpha = 0.2f)
                    3 -> Color(0xFFCD7F32).copy(alpha = 0.2f)
                    else -> MaterialTheme.colorScheme.surfaceVariant
                },
                shape = RoundedCornerShape(8.dp),
            )
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val rankEmoji = when (rank) {
            1 -> "🥇"
            2 -> "🥈"
            3 -> "🥉"
            else -> rank.toString()
        }

        Text(
            rankEmoji,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(0.1f),
        )

        Text(
            playerName,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(0.7f),
        )

        Text(
            score.toString(),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(0.2f),
        )
    }
}

/**
 * Create Tournament Dialog.
 */
@Composable
private fun CreateTournamentDialog(
    onConfirm: (String, List<String>, Int, Double) -> Unit,
    onDismiss: () -> Unit,
) {
    var name by remember { mutableStateOf("Grand Championship") }
    var playersText by remember { mutableStateOf("You,Bot 1,Bot 2,Bot 3") }
    var rounds by remember { mutableStateOf("3") }
    var entryFee by remember { mutableStateOf("1000") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(12.dp),
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Create Tournament", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Tournament Name") },
            modifier = Modifier.fillMaxWidth(),
        )

        OutlinedTextField(
            value = playersText,
            onValueChange = { playersText = it },
            label = { Text("Players (comma-separated)") },
            modifier = Modifier.fillMaxWidth(),
        )

        OutlinedTextField(
            value = rounds,
            onValueChange = { rounds = it },
            label = { Text("Rounds per Player") },
            modifier = Modifier.fillMaxWidth(),
        )

        OutlinedTextField(
            value = entryFee,
            onValueChange = { entryFee = it },
            label = { Text("Entry Fee (NGN)") },
            modifier = Modifier.fillMaxWidth(),
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f)) {
                Text("Cancel")
            }

            Button(
                onClick = {
                    onConfirm(
                        name,
                        playersText.split(",").map { it.trim() },
                        rounds.toIntOrNull() ?: 3,
                        entryFee.toDoubleOrNull() ?: 1000.0,
                    )
                },
                modifier = Modifier.weight(1f),
            ) {
                Text("Create")
            }
        }
    }
}
