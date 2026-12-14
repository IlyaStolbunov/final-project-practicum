package com.example.playlist_maker_android_stolbunovilya.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlist_maker_android_stolbunovilya.domain.api.PlaylistsRepository
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackRepository
import com.example.playlist_maker_android_stolbunovilya.domain.model.Playlist
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class PlaylistViewModel(
    private val playlistsRepository: PlaylistsRepository,
    private val tracksRepository: TrackRepository,
    private val playlistId: Long
) : ViewModel() {

    val playlist: Flow<Playlist?> = playlistsRepository.getPlaylist(playlistId)

    fun removeTrackFromPlaylist(track: Track) {
        viewModelScope.launch {
            tracksRepository.removeTrackFromPlaylist(track.id, playlistId)
        }
    }
}
