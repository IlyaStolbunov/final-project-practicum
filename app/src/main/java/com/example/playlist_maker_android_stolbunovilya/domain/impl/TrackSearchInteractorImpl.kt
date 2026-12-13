package com.example.playlist_maker_android_stolbunovilya.domain.impl

import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackSearchInteractor
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackRepository
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import com.example.playlist_maker_android_stolbunovilya.domain.model.Resource

class TrackSearchInteractorImpl(private val repository: TrackRepository) : TrackSearchInteractor {

    override suspend fun searchTracks(expression: String): Resource<List<Track>> {
        return repository.searchTracks(expression)
    }
}
