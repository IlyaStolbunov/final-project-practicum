package com.example.playlist_maker_android_stolbunovilya.data.network

import com.example.playlist_maker_android_stolbunovilya.data.DatabaseMock
import com.example.playlist_maker_android_stolbunovilya.domain.api.PlaylistsRepository

class PlaylistsRepositoryImpl(private val database: DatabaseMock) : PlaylistsRepository {
    override fun getAllPlaylists() = database.getAllPlaylists()
    override fun getPlaylist(playlistId: Long) = database.getPlaylist(playlistId)
    override suspend fun addNewPlaylist(name: String, description: String) = database.addNewPlaylist(name, description, null)
}
