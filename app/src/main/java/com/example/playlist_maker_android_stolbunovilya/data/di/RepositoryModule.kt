package com.example.playlist_maker_android_stolbunovilya.data.di

import com.example.playlist_maker_android_stolbunovilya.data.NetworkClient
import com.example.playlist_maker_android_stolbunovilya.data.network.NetworkClientImpl
import com.example.playlist_maker_android_stolbunovilya.data.network.TrackRepositoryImpl
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackRepository
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackSearchInteractor
import com.example.playlist_maker_android_stolbunovilya.domain.impl.TrackSearchInteractorImpl
import org.koin.dsl.module

val repositoryModule = module {
    // Создаем NetworkClient
    factory<NetworkClient> {
        NetworkClientImpl()
    }
    // Создаем TrackRepository и передаем в него NetworkClient
    factory<TrackRepository> {
        TrackRepositoryImpl(get())
    }
    // Дополнительно регистрируем Interactor (понадобится для TrackViewModel)
    factory<TrackSearchInteractor> {
        TrackSearchInteractorImpl(get())
    }
}