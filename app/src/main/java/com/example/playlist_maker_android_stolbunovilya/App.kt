package com.example.playlist_maker_android_stolbunovilya

import android.app.Application
import com.example.playlist_maker_android_stolbunovilya.data.di.databaseModule
import com.example.playlist_maker_android_stolbunovilya.data.di.networkModule
import com.example.playlist_maker_android_stolbunovilya.data.di.preferencesModule
import com.example.playlist_maker_android_stolbunovilya.data.di.repositoryModule
import com.example.playlist_maker_android_stolbunovilya.data.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(
                networkModule,
                databaseModule,
                preferencesModule,
                repositoryModule,
                viewModelModule
            )
        }
    }
}
