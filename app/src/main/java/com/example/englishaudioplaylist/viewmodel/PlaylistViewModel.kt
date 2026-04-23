package com.example.englishaudioplaylist.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.englishaudioplaylist.data.AudioItem
import com.example.englishaudioplaylist.data.PlaylistRepository
import com.example.englishaudioplaylist.player.AudioPlayerManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PlaylistViewModel(
    application: Application,
) : AndroidViewModel(application) {
    private val repository = PlaylistRepository(application.applicationContext)
    private val playerManager = AudioPlayerManager(application.applicationContext)

    private val _uiState = MutableStateFlow(PlaylistUiState())
    val uiState: StateFlow<PlaylistUiState> = _uiState.asStateFlow()

    init {
        observePlaybackState()
        loadPlaylist()
    }

    fun loadPlaylist() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null,
                )
            }

            val result = withContext(Dispatchers.IO) {
                repository.loadPlaylist()
            }

            result
                .onSuccess { items ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            items = items,
                            errorMessage = null,
                        )
                    }
                }
                .onFailure {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            items = emptyList(),
                            errorMessage = "Failed to load audio files.",
                        )
                    }
                }
        }
    }

    fun onAudioItemClick(item: AudioItem) {
        viewModelScope.launch {
            val result = playerManager.play(item)
            if (result.isFailure) {
                _uiState.update {
                    it.copy(errorMessage = "Unable to play the selected audio file.")
                }
            } else {
                _uiState.update {
                    it.copy(errorMessage = null)
                }
            }
        }
    }

    fun stopPlayback() {
        playerManager.stop()
    }

    fun releasePlayer() {
        playerManager.release()
    }

    override fun onCleared() {
        playerManager.release()
        super.onCleared()
    }

    private fun observePlaybackState() {
        viewModelScope.launch {
            playerManager.currentPlayingFileName.collectLatest { fileName ->
                _uiState.update {
                    it.copy(currentPlayingFileName = fileName)
                }
            }
        }
    }
}
