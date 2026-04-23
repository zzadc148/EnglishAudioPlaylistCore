package com.example.englishaudioplaylist.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.englishaudioplaylist.data.AudioItem
import com.example.englishaudioplaylist.ui.component.AudioListItem
import com.example.englishaudioplaylist.viewmodel.PlaylistUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaylistScreen(
    uiState: PlaylistUiState,
    onAudioItemClick: (AudioItem) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = "English Audio Playlist")
                },
            )
        },
    ) { paddingValues ->
        when {
            uiState.isLoading -> {
                CenteredState(
                    title = "Loading playlist...",
                    paddingValues = paddingValues,
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.errorMessage != null && uiState.items.isEmpty() -> {
                CenteredState(
                    title = "Failed to load audio files.",
                    subtitle = "Check files in assets/audio, then try again.",
                    paddingValues = paddingValues,
                ) {
                    Button(onClick = onRetry) {
                        Text(text = "Retry")
                    }
                }
            }

            uiState.items.isEmpty() -> {
                CenteredState(
                    title = "No audio files",
                    subtitle = "Add audio files to assets/audio, rebuild, and reinstall the app.",
                    paddingValues = paddingValues,
                )
            }

            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    if (uiState.errorMessage != null) {
                        ErrorBanner(message = uiState.errorMessage)
                    }

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 24.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(
                            items = uiState.items,
                            key = { item -> item.fileName },
                        ) { item ->
                            AudioListItem(
                                item = item,
                                isPlaying = uiState.currentPlayingFileName == item.fileName,
                                onClick = { onAudioItemClick(item) },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CenteredState(
    title: String,
    paddingValues: PaddingValues,
    subtitle: String? = null,
    action: @Composable (() -> Unit)? = null,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(horizontal = 24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
            )

            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }

            action?.invoke()
        }
    }
}

@Composable
private fun ErrorBanner(
    message: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.errorContainer,
        shape = MaterialTheme.shapes.large,
    ) {
        Text(
            text = message,
            color = MaterialTheme.colorScheme.onErrorContainer,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(16.dp),
        )
    }
}
