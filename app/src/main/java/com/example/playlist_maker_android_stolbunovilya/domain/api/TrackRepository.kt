package com.example.playlist_maker_android_stolbunovilya.domain.api

import com.example.playlist_maker_android_stolbunovilya.domain.model.Track

interface TrackRepository {
    fun searchTracks(expression: String): List<Track>

    suspend fun searchTracksContains(expression: String): List<Track>
}