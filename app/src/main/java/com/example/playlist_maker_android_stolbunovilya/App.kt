package com.example.playlist_maker_android_stolbunovilya

import android.app.Application
import com.example.playlist_maker_android_stolbunovilya.data.di.repositoryModule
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
                    SearchViewModel(get())
                }
                // Регистрируем TrackViewModel. (trackId: String) — это указание для Koin,
                // что при создании мы передадим сюда строку.
                viewModel { (trackId: String) ->
                    TrackViewModel(trackId, get())
                }
            }

            modules(repositoryModule, viewModelModule)
        }
    }
}