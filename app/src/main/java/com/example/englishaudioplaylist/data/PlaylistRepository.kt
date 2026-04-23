package com.example.englishaudioplaylist.data

import android.content.Context

class PlaylistRepository(
    private val context: Context,
) {
    fun loadPlaylist(): Result<List<AudioItem>> {
        return try {
            val items = context.assets
                .list(AUDIO_DIRECTORY)
                .orEmpty()
                .map { it.trim() }
                .filter { fileName ->
                    fileName.isNotEmpty() && SUPPORTED_EXTENSIONS.any { extension ->
                        fileName.endsWith(".$extension", ignoreCase = true)
                    }
                }
                .sortedWith(compareBy(String.CASE_INSENSITIVE_ORDER) { it })
                .map { fileName -> AudioItem(fileName = fileName) }

            Result.success(items)
        } catch (exception: Exception) {
            Result.failure(
                IllegalStateException("Failed to scan audio assets.", exception),
            )
        }
    }

    private companion object {
        const val AUDIO_DIRECTORY = "audio"
        val SUPPORTED_EXTENSIONS = setOf("mp3", "m4a", "wav")
    }
}
