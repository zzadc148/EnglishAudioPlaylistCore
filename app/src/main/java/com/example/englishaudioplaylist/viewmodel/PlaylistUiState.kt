package com.example.englishaudioplaylist.viewmodel

import com.example.englishaudioplaylist.data.AudioItem

data class PlaylistUiState(
    val isLoading: Boolean = true,
    val items: List<AudioItem> = emptyList(),
    val currentPlayingFileName: String? = null,
    val errorMessage: String? = null,
)
