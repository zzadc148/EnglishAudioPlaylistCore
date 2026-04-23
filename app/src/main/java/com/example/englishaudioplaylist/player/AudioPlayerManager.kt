package com.example.englishaudioplaylist.player

import android.content.Context
import android.media.MediaPlayer
import com.example.englishaudioplaylist.data.AudioItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AudioPlayerManager(
    context: Context,
) {
    private val assetManager = context.applicationContext.assets
    private val _currentPlayingFileName = MutableStateFlow<String?>(null)

    val currentPlayingFileName: StateFlow<String?> = _currentPlayingFileName.asStateFlow()

    private var mediaPlayer: MediaPlayer? = null

    @Synchronized
    fun play(item: AudioItem): Result<Unit> {
        return try {
            assetManager.openFd(item.assetPath).use { descriptor ->
                releaseInternal()

                val player = MediaPlayer().apply {
                    setOnCompletionListener {
                        releaseInternal()
                    }
                    setOnErrorListener { _, _, _ ->
                        releaseInternal()
                        true
                    }
                    setDataSource(
                        descriptor.fileDescriptor,
                        descriptor.startOffset,
                        descriptor.length,
                    )
                    prepare()
                    start()
                }

                mediaPlayer = player
                _currentPlayingFileName.value = item.fileName
            }

            Result.success(Unit)
        } catch (exception: Exception) {
            releaseInternal()
            Result.failure(
                IllegalStateException("Unable to play ${item.fileName}.", exception),
            )
        }
    }

    @Synchronized
    fun stop() {
        releaseInternal()
    }

    @Synchronized
    fun release() {
        releaseInternal()
    }

    @Synchronized
    private fun releaseInternal() {
        mediaPlayer?.let { player ->
            runCatching { player.setOnCompletionListener(null) }
            runCatching { player.setOnErrorListener(null) }
            runCatching {
                if (player.isPlaying) {
                    player.stop()
                }
            }
            runCatching { player.reset() }
            runCatching { player.release() }
        }

        mediaPlayer = null
        _currentPlayingFileName.value = null
    }
}
