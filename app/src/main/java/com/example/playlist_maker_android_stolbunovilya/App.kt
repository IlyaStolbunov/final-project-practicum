package com.example.playlist_maker_android_stolbunovilya

import android.app.Application
import com.example.playlist_maker_android_stolbunovilya.data.di.repositoryModule
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.PlaylistsViewModel
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.SearchViewModel
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.TrackViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.context.startKoin
import org.koin.dsl.module

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            val viewModelModule = module {
                viewModel {
                    SearchViewModel(get(), get())
                }
                viewModel { (trackJson: String) ->
                    TrackViewModel(trackJson, get(), get())
                }
                viewModel {
                    PlaylistsViewModel(get(), get())
                }
            }
            modules(repositoryModule, viewModelModule)
        }
    }
}