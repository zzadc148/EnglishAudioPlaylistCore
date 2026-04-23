package com.example.englishaudioplaylist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import com.example.englishaudioplaylist.ui.theme.EnglishAudioPlaylistTheme
import com.example.englishaudioplaylist.viewmodel.PlaylistViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: PlaylistViewModel by viewModels()

    private val playbackObserver = object : DefaultLifecycleObserver {
        override fun onStart(owner: LifecycleOwner) {
            viewModel.loadPlaylist()
        }

        override fun onStop(owner: LifecycleOwner) {
            viewModel.stopPlayback()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycle.addObserver(playbackObserver)
        enableEdgeToEdge()

        setContent {
            EnglishAudioPlaylistTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    EnglishAudioPlaylistApp(viewModel = viewModel)
                }
            }
        }
    }

    override fun onDestroy() {
        lifecycle.removeObserver(playbackObserver)
        viewModel.releasePlayer()
        super.onDestroy()
    }
}
