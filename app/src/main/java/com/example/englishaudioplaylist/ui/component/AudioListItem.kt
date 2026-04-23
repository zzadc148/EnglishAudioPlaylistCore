package com.example.englishaudioplaylist.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.englishaudioplaylist.data.AudioItem
import com.example.englishaudioplaylist.ui.theme.PlaylistActiveContainer
import com.example.englishaudioplaylist.ui.theme.PlaylistActiveLabel
import com.example.englishaudioplaylist.ui.theme.PlaylistActiveText

@Composable
fun AudioListItem(
    item: AudioItem,
    isPlaying: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val containerColor = if (isPlaying) {
        PlaylistActiveContainer
    } else {
        MaterialTheme.colorScheme.surface
    }

    val titleColor = if (isPlaying) {
        PlaylistActiveText
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    val supportingColor = if (isPlaying) {
        PlaylistActiveLabel
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        color = containerColor,
        shape = RoundedCornerShape(20.dp),
        tonalElevation = if (isPlaying) 4.dp else 1.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = item.displayTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = titleColor,
                )
                Text(
                    text = if (isPlaying) "Now playing" else "Tap to play",
                    style = MaterialTheme.typography.bodyMedium,
                    color = supportingColor,
                )
            }

            if (isPlaying) {
                Surface(
                    color = PlaylistActiveLabel,
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier.widthIn(min = 76.dp),
                ) {
                    Text(
                        text = "Playing",
                        color = Color.White,
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    )
                }
            }
        }
    }
}
