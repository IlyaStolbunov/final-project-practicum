package com.example.playlist_maker_android_stolbunovilya.data.repository

import com.example.playlist_maker_android_stolbunovilya.data.NetworkClient
import com.example.playlist_maker_android_stolbunovilya.data.database.AppDatabase
import com.example.playlist_maker_android_stolbunovilya.data.database.entity.PlaylistTrackEntity
import com.example.playlist_maker_android_stolbunovilya.data.database.mapper.toEntity
import com.example.playlist_maker_android_stolbunovilya.data.database.mapper.toTrack
import com.example.playlist_maker_android_stolbunovilya.data.dto.TrackDto
import com.example.playlist_maker_android_stolbunovilya.data.dto.TracksSearchRequest
import com.example.playlist_maker_android_stolbunovilya.data.dto.TracksSearchResponse
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackRepository
import com.example.playlist_maker_android_stolbunovilya.domain.model.Resource
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

class TrackRepositoryImpl(
    private val networkClient: NetworkClient,
    database: AppDatabase
) : TrackRepository {

    private val tracksDao = database.tracksDao()
    private val playlistTracksDao = database.playlistTracksDao()

    override suspend fun searchTracks(expression: String): Resource<List<Track>> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))

        if (response.resultCode != 200 || response !is TracksSearchResponse) {
            return Resource.Error(response.errorMessage)
        }

        return Resource.Success(response.results.orEmpty().map { it.toDomain() })
    }

    override fun getTrackByNameAndArtist(track: Track): Flow<Track?> =
        tracksDao.getTrackByNameAndArtist(track.trackName, track.artistName)
            .map { it?.toTrack() }

    override fun getFavoriteTracks(): Flow<List<Track>> =
        tracksDao.getFavoriteTracks().map { tracks ->
            tracks.map { it.toTrack() }
        }

    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        tracksDao.insertTrack(track.copy(favorite = isFavorite).toEntity())
    }

    override suspend fun addTrackToPlaylist(track: Track, playlistId: Long) {
        tracksDao.insertTrackIfAbsent(track.toEntity())
        playlistTracksDao.insertTrackToPlaylist(
            PlaylistTrackEntity(
                playlistId = playlistId,
                trackId = track.id
            )
        )
    }

    override suspend fun removeTrackFromPlaylist(trackId: Long, playlistId: Long) {
        playlistTracksDao.removeTrackFromPlaylist(playlistId, trackId)
    }
}

private fun TrackDto.toDomain(): Track = Track(
    id = trackId ?: 0L,
    trackName = trackName.orEmpty(),
    artistName = artistName.orEmpty(),
    trackTime = trackTimeMillis
        ?.takeIf { it > 0 }
        ?.let(::formatDuration)
        .orEmpty(),
    image = artworkUrl100.orEmpty()
)

private fun formatDuration(millis: Long): String =
    SimpleDateFormat("mm:ss", Locale.getDefault())
        .apply { timeZone = TimeZone.getTimeZone("UTC") }
        .format(millis)
