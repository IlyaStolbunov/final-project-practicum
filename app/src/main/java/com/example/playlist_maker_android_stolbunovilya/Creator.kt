package com.example.playlist_maker_android_stolbunovilya

import com.example.playlist_maker_android_stolbunovilya.data.network.NetworkClientImpl
import com.example.playlist_maker_android_stolbunovilya.data.network.TrackRepositoryImpl
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackRepository
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackSearchInteractor
import com.example.playlist_maker_android_stolbunovilya.domain.impl.TrackSearchInteractorImpl

object Creator {
    fun getRepository(): TrackRepository {
        return TrackRepositoryImpl(NetworkClientImpl())
    }

    fun provideTracksInteractor(): TrackSearchInteractor {
        return TrackSearchInteractorImpl(getRepository())
    }
}