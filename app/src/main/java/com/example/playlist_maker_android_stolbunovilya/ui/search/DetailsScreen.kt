package com.example.playlist_maker_android_stolbunovilya.ui.search

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track

@Composable
fun DetailsScreen(track: Track) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "Экран трека: ${track.trackName}")
    }
}