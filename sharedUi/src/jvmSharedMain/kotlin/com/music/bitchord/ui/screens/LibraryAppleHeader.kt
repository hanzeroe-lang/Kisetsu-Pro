package com.music.bitchord.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Album
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PlaylistPlay
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.music.bitchord.ui.components.PAGE_GUTTER

private val LikeGradient = Brush.linearGradient(
    listOf(
        Color(0xFFF9258F),
        Color(0xFFFF744D),
        Color(0xFF9B30E8),
        Color(0xFF2F68F5),
        Color(0xFF00DBE5),
    ),
)

private val AppleLibraryRed = Color(0xFFF5424E)

/**
 * The Apple Music-style head of Library: the gradient heart for Liked Songs,
 * then the plain list of collections. Each row opens the matching shelf.
 */
@Composable
internal fun LibraryAppleHeader(onOpen: (String) -> Unit) {
    Column(modifier = Modifier.padding(horizontal = PAGE_GUTTER)) {
        Spacer(Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .size(160.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(LikeGradient)
                .clickable { onOpen("Liked Songs") },
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                Icons.Rounded.Favorite,
                contentDescription = "Liked Songs",
                tint = Color.White,
                modifier = Modifier.size(84.dp),
            )
        }
        Spacer(Modifier.height(6.dp))
        Text(
            text = "Liked Songs",
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(Modifier.height(22.dp))
        val rows = listOf(
            "Playlists" to Icons.Rounded.PlaylistPlay,
            "Artists" to Icons.Rounded.Person,
            "Albums" to Icons.Rounded.Album,
            "Songs" to Icons.Rounded.MusicNote,
            "Podcasts" to Icons.Rounded.Mic,
            "Local Files" to Icons.Rounded.Folder,
            "Recently Played" to Icons.Rounded.History,
            "Shared" to Icons.Rounded.People,
        )
        rows.forEach { (label, icon) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .clickable { onOpen(label) },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(icon, contentDescription = null, tint = AppleLibraryRed, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(16.dp))
                Text(
                    text = label,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
            HorizontalDivider(
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                thickness = 0.5.dp,
            )
        }
        Spacer(Modifier.height(16.dp))
    }
}
