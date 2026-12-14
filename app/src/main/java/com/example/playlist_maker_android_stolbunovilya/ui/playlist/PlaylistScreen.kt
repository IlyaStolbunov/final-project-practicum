package com.example.playlist_maker_android_stolbunovilya.ui.playlist

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.playlist_maker_android_stolbunovilya.R
import com.example.playlist_maker_android_stolbunovilya.domain.model.Playlist
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import com.example.playlist_maker_android_stolbunovilya.ui.common.PlaylistTopBar
import com.example.playlist_maker_android_stolbunovilya.ui.common.formatMinutesCount
import com.example.playlist_maker_android_stolbunovilya.ui.common.formatTracksCount
import com.example.playlist_maker_android_stolbunovilya.ui.search.TrackListItem
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.PlaylistViewModel

@Composable
fun PlaylistScreen(
    modifier: Modifier = Modifier,
    playlistViewModel: PlaylistViewModel,
    navigateToTrack: (Track) -> Unit,
    navigateBack: () -> Unit
) {
    val playlist by playlistViewModel.playlist.collectAsState(initial = null)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        PlaylistTopBar(onBack = navigateBack)

        val currentPlaylist = playlist
        if (currentPlaylist == null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Color(0xFF3772E7))
            }
        } else {
            PlaylistContent(
                playlist = currentPlaylist,
                navigateToTrack = navigateToTrack,
                onTrackLongClick = { track ->
                    playlistViewModel.removeTrackFromPlaylist(track)
                }
            )
        }
    }
}

@Composable
private fun PlaylistContent(
    playlist: Playlist,
    navigateToTrack: (Track) -> Unit,
    onTrackLongClick: (Track) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            PlaylistHeader(playlist = playlist)
        }
        items(playlist.tracks) { track ->
            TrackListItem(
                track = track,
                onLongClick = { onTrackLongClick(track) },
                onClick = { navigateToTrack(track) },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}

@Composable
private fun PlaylistHeader(playlist: Playlist) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_add_photo),
                contentDescription = stringResource(R.string.playlist_cover),
                modifier = Modifier
                    .size(80.dp)
                    .offset(y = 24.dp)
            )
            val coverImageUri = playlist.coverImageUri
            if (!coverImageUri.isNullOrBlank()) {
                AsyncImage(
                    model = Uri.parse(coverImageUri),
                    contentDescription = stringResource(R.string.playlist_cover),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = playlist.name,
            color = Color(0xFF1A1B22),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (playlist.description.isNotBlank()) {
            Text(
                text = playlist.description,
                color = Color(0xFF1A1B22),
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
        }

        val minutes = playlist.totalDurationMinutes()
        val tracksCount = playlist.tracks.size
        Text(
            text = formatMinutesCount(minutes) + " • " + formatTracksCount(tracksCount),
            color = Color(0xFF1A1B22),
            fontSize = 18.sp
        )
    }
}

private fun Playlist.totalDurationMinutes(): Int =
    tracks.sumOf { parseTrackTimeSeconds(it.trackTime) } / 60

private fun parseTrackTimeSeconds(time: String): Int {
    val parts = time.split(":")
    return when (parts.size) {
        2 -> (parts[0].toIntOrNull() ?: 0) * 60 + (parts[1].toIntOrNull() ?: 0)
        1 -> parts[0].toIntOrNull() ?: 0
        else -> 0
    }
}
