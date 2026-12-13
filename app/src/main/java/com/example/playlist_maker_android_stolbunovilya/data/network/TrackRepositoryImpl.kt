package com.example.playlist_maker_android_stolbunovilya.data.network

import com.example.playlist_maker_android_stolbunovilya.data.DatabaseMock
import com.example.playlist_maker_android_stolbunovilya.data.NetworkClient
import com.example.playlist_maker_android_stolbunovilya.data.dto.TrackDto
import com.example.playlist_maker_android_stolbunovilya.data.dto.TracksSearchRequest
import com.example.playlist_maker_android_stolbunovilya.data.dto.TracksSearchResponse
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackRepository
import com.example.playlist_maker_android_stolbunovilya.domain.model.Resource
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

class TrackRepositoryImpl(
    private val networkClient: NetworkClient,
    private val database: DatabaseMock
) : TrackRepository {

    override suspend fun searchTracks(expression: String): Resource<List<Track>> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))

        if (response.resultCode != 200 || response !is TracksSearchResponse) {
            return Resource.Error(response.errorMessage)
        }

        return Resource.Success(response.results.orEmpty().map { it.toDomain() })
    }

    override fun getFavoriteTracks() = database.getFavoriteTracks()

    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        database.saveTrack(track.copy(favorite = isFavorite))
        database.updateFavoriteStatus(track.id, isFavorite)
    }

    override suspend fun addTrackToPlaylist(track: Track, playlistId: Long) {
        database.saveTrack(track)
        database.addTrackToPlaylist(track.id, playlistId)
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
