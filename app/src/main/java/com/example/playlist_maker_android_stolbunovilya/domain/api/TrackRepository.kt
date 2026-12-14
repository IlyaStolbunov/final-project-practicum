package com.example.playlist_maker_android_stolbunovilya.domain.api

import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import com.example.playlist_maker_android_stolbunovilya.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface TrackRepository {
    suspend fun searchTracks(expression: String): Resource<List<Track>>
    fun getTrackByNameAndArtist(track: Track): Flow<Track?>
    fun getFavoriteTracks(): Flow<List<Track>>
    suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean)
    suspend fun addTrackToPlaylist(track: Track, playlistId: Long)
    suspend fun removeTrackFromPlaylist(trackId: Long, playlistId: Long)
}
