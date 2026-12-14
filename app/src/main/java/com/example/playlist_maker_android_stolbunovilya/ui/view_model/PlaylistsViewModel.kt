package com.example.playlist_maker_android_stolbunovilya.ui.view_model

import androidx.lifecycle.ViewModel
import com.example.playlist_maker_android_stolbunovilya.domain.api.PlaylistsRepository
import com.example.playlist_maker_android_stolbunovilya.domain.model.Playlist
import kotlinx.coroutines.flow.Flow

class PlaylistsViewModel(
    private val playlistsRepository: PlaylistsRepository
) : ViewModel() {

    val playlists: Flow<List<Playlist>> = playlistsRepository.getAllPlaylists()
}
