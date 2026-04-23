package com.example.englishaudioplaylist

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.englishaudioplaylist.ui.screen.PlaylistScreen
import com.example.englishaudioplaylist.viewmodel.PlaylistViewModel

@Composable
fun EnglishAudioPlaylistApp(
    viewModel: PlaylistViewModel,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PlaylistScreen(
        uiState = uiState,
        onAudioItemClick = viewModel::onAudioItemClick,
        onRetry = viewModel::loadPlaylist,
    )
}
