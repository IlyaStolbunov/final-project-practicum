package com.example.playlist_maker_android_stolbunovilya.data

import com.example.playlist_maker_android_stolbunovilya.domain.model.Playlist
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class DatabaseMock {
    private val historyList = mutableListOf<String>()
    private val playlists = mutableListOf<Playlist>()
    private val playlistIdCounter = java.util.concurrent.atomic.AtomicLong(0)
    private val trackIdCounter = java.util.concurrent.atomic.AtomicLong(0)
    private val tracks = mutableListOf<Track>()
    private val playlistTrackRefs = mutableListOf<Pair<Long, Long>>()

    fun getHistory(): List<String> = historyList.toList()
    fun addToHistory(word: String) { if (word.isNotEmpty() && !historyList.contains(word)) historyList.add(0, word) }

    fun getAllPlaylists(): Flow<List<Playlist>> = flow {
        delay(500)
        emit(playlists.map { it.copy(tracks = tracksForPlaylist(it.id)) })
    }

    fun getPlaylist(playlistId: Long): Flow<Playlist?> = flow {
        delay(500)
        emit(playlists.find { it.id == playlistId }?.copy(tracks = tracksForPlaylist(playlistId)))
    }

    fun getFavoriteTracks(): Flow<List<Track>> = flow {
        delay(300)
        emit(tracks.filter { it.favorite })
    }

    fun addNewPlaylist(name: String, description: String, coverImageUri: String?) {
        playlists.add(Playlist(playlistIdCounter.incrementAndGet(), name, description, coverImageUri, emptyList()))
    }

    fun addTrackToPlaylist(trackId: Long, playlistId: Long) {
        if (!playlistTrackRefs.contains(playlistId to trackId)) playlistTrackRefs.add(playlistId to trackId)
    }

    fun saveTrack(track: Track) {
        if (tracks.none { it.id == track.id }) tracks.add(track)
    }

    fun updateFavoriteStatus(trackId: Long, isFavorite: Boolean) {
        val index = tracks.indexOfFirst { it.id == trackId }
        if (index != -1) {
            tracks[index] = tracks[index].copy(favorite = isFavorite)
        }
    }

    suspend fun searchTracks(expression: String): List<Track> {
        delay(1000)
        return tracks.filter { it.trackName.contains(expression, true) || it.artistName.contains(expression, true) }
    }

    private fun tracksForPlaylist(playlistId: Long): List<Track> {
        val trackIds = playlistTrackRefs.filter { it.first == playlistId }.map { it.second }
        return tracks.filter { it.id in trackIds }
    }

    init {
        tracks.addAll(listOf(
            Track(trackIdCounter.incrementAndGet(), "Yesterday (Remastered 2009)", "The Beatles", "2:55", "", false),
            Track(trackIdCounter.incrementAndGet(), "Here Comes The Sun", "The Beatles", "4:01", "", false),
            Track(trackIdCounter.incrementAndGet(), "No Reply", "The Beatles", "5:12", "", false),
            Track(trackIdCounter.incrementAndGet(), "Let It Be", "The Beatles", "6:01", "", false),
            Track(trackIdCounter.incrementAndGet(), "Girl", "The Beatles", "4:11", "", false),
            Track(trackIdCounter.incrementAndGet(), "Michelle", "The Beatles", "3:01", "", false),
            Track(trackIdCounter.incrementAndGet(), "Eleanor Rigby", "The Beatles", "6:12", "", false),
            Track(trackIdCounter.incrementAndGet(), "Come Together", "The Beatles", "4:09", "", false)
        ))
        playlists.addAll(listOf(
            Playlist(playlistIdCounter.incrementAndGet(), "Best songs 2021", "My favorite tracks", null, emptyList()),
            Playlist(playlistIdCounter.incrementAndGet(), "Summer Party", "Beach vibes", null, emptyList())
        ))
        val firstPlaylistId = playlists.first().id
        tracks.take(4).forEach { playlistTrackRefs.add(firstPlaylistId to it.id) }
        historyList.addAll(listOf("Rammstein", "Queen", "Bruno Mars"))
    }
}
