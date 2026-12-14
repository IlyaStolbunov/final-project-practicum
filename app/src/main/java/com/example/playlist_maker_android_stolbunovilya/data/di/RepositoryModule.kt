package com.example.playlist_maker_android_stolbunovilya.data.di

import com.example.playlist_maker_android_stolbunovilya.data.repository.PlaylistsRepositoryImpl
import com.example.playlist_maker_android_stolbunovilya.data.repository.SearchHistoryRepositoryImpl
import com.example.playlist_maker_android_stolbunovilya.data.repository.TrackRepositoryImpl
import com.example.playlist_maker_android_stolbunovilya.domain.api.PlaylistsRepository
import com.example.playlist_maker_android_stolbunovilya.domain.api.SearchHistoryRepository
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackRepository
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.PlaylistViewModel
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.PlaylistsViewModel
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.FavoritesViewModel
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.NewPlaylistViewModel
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.SearchViewModel
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.TrackViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val repositoryModule = module {
    factory<TrackRepository> { TrackRepositoryImpl(get(), get()) }
    factory<PlaylistsRepository> { PlaylistsRepositoryImpl(get()) }
    factory<SearchHistoryRepository> { SearchHistoryRepositoryImpl(get()) }
}

val viewModelModule = module {
    viewModel { SearchViewModel(get(), get()) }
    viewModel { PlaylistsViewModel(get()) }
    viewModel { FavoritesViewModel(get()) }
    viewModel { NewPlaylistViewModel(get()) }
    viewModel { (playlistId: Long) -> PlaylistViewModel(get(), get(), playlistId) }
    viewModel { (trackJson: String) -> TrackViewModel(trackJson, get(), get()) }
}
