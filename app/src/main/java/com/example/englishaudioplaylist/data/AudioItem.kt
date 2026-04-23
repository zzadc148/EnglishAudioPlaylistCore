package com.example.englishaudioplaylist.data

data class AudioItem(
    val fileName: String,
) {
    val displayTitle: String
        get() = fileName.substringBeforeLast(".").ifBlank { fileName }

    val assetPath: String
        get() = "audio/$fileName"
}
