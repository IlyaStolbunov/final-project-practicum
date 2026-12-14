package com.example.playlist_maker_android_stolbunovilya.domain.api

import com.example.playlist_maker_android_stolbunovilya.domain.model.Playlist
import kotlinx.coroutines.flow.Flow

interface PlaylistsRepository {
    fun getAllPlaylists(): Flow<List<Playlist>>
    fun getPlaylist(playlistId: Long): Flow<Playlist?>
    suspend fun addNewPlaylist(
        name: String,
        description: String,
        coverImageUri: String?
    )
}
