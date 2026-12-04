package com.example.playlist_maker_android_stolbunovilya.domain.api

import com.example.playlist_maker_android_stolbunovilya.domain.model.Track

interface TrackSearchInteractor {
    suspend fun searchTracks(expression: String): List<Track>
}