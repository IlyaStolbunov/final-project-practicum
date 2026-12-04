package com.example.playlist_maker_android_stolbunovilya.data.network

import com.example.playlist_maker_android_stolbunovilya.data.DatabaseMock
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackRepository
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track

class TrackRepositoryImpl(private val database: DatabaseMock) : TrackRepository {
    override suspend fun searchTracks(expression: String) = database.searchTracks(expression)
    override fun getFavoriteTracks() = database.getFavoriteTracks()
    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) = database.updateFavoriteStatus(track.id, isFavorite)
    override suspend fun addTrackToPlaylist(trackId: Long, playlistId: Long) = database.addTrackToPlaylist(trackId, playlistId)
}