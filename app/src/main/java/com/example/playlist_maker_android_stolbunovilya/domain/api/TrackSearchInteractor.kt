package com.example.playlist_maker_android_stolbunovilya.domain.api

import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import com.example.playlist_maker_android_stolbunovilya.domain.model.Resource

interface TrackSearchInteractor {
    suspend fun searchTracks(expression: String): Resource<List<Track>>
}
