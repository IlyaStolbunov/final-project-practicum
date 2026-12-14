package com.example.playlist_maker_android_stolbunovilya.ui.view_model

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlist_maker_android_stolbunovilya.domain.api.PlaylistsRepository
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackRepository
import com.example.playlist_maker_android_stolbunovilya.domain.model.Playlist
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue

class TrackViewModel(
    trackJson: String,
    private val tracksRepository: TrackRepository,
    playlistsRepository: PlaylistsRepository
) : ViewModel() {

    var track by mutableStateOf(Gson().fromJson(trackJson, Track::class.java))
        private set

    val playlists: Flow<List<Playlist>> = playlistsRepository.getAllPlaylists()

    init {
        viewModelScope.launch {
            tracksRepository.getTrackByNameAndArtist(track)
                .collect { savedTrack ->
                    if (savedTrack != null && savedTrack.favorite != track.favorite) {
                        track = track.copy(favorite = savedTrack.favorite)
                    }
                }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            val newStatus = !track.favorite
            val updatedTrack = track.copy(favorite = newStatus)
            tracksRepository.updateTrackFavoriteStatus(updatedTrack, newStatus)
            track = updatedTrack
        }
    }

    fun addToPlaylist(playlistId: Long) {
        viewModelScope.launch {
            tracksRepository.addTrackToPlaylist(track, playlistId)
        }
    }
}
