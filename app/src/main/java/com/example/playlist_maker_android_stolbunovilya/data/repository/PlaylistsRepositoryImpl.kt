package com.example.playlist_maker_android_stolbunovilya.data.repository

import com.example.playlist_maker_android_stolbunovilya.data.database.AppDatabase
import com.example.playlist_maker_android_stolbunovilya.data.database.entity.PlaylistEntity
import com.example.playlist_maker_android_stolbunovilya.data.database.mapper.toPlaylist
import com.example.playlist_maker_android_stolbunovilya.domain.api.PlaylistsRepository
import com.example.playlist_maker_android_stolbunovilya.domain.model.Playlist
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PlaylistsRepositoryImpl(
    database: AppDatabase
) : PlaylistsRepository {

    private val playlistDao = database.playlistDao()

    override fun getAllPlaylists(): Flow<List<Playlist>> =
        playlistDao.getAllPlaylists().map { playlists ->
            playlists.map { it.toPlaylist() }
        }

    override fun getPlaylist(playlistId: Long): Flow<Playlist?> =
        playlistDao.getPlaylist(playlistId).map { it?.toPlaylist() }

    override suspend fun addNewPlaylist(
        name: String,
        description: String,
        coverImageUri: String?
    ) {
        playlistDao.insertPlaylist(
            PlaylistEntity(
                name = name,
                description = description,
                coverImageUri = coverImageUri
            )
        )
    }
}
