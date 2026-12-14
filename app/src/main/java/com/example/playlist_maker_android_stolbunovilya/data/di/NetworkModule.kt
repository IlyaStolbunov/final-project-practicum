package com.example.playlist_maker_android_stolbunovilya.data.di

import com.example.playlist_maker_android_stolbunovilya.data.NetworkClient
import com.example.playlist_maker_android_stolbunovilya.data.network.ITunesApiService
import com.example.playlist_maker_android_stolbunovilya.data.network.RetrofitNetworkClient
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

private const val ITUNES_BASE_URL = "https://itunes.apple.com/"

val networkModule = module {
    single<Gson> { GsonBuilder().create() }

    single<ITunesApiService> {
        Retrofit.Builder()
            .baseUrl(ITUNES_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create(get()))
            .build()
            .create(ITunesApiService::class.java)
    }

    single<NetworkClient> { RetrofitNetworkClient(get()) }
}
