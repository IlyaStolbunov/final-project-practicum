package com.example.playlist_maker_android_stolbunovilya.data.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.playlist_maker_android_stolbunovilya.data.preferences.SearchHistoryPreferences
import org.koin.dsl.module

private val Context.searchHistoryDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "search_history"
)

val preferencesModule = module {
    single<DataStore<Preferences>> { get<Context>().searchHistoryDataStore }
    single { SearchHistoryPreferences(get()) }
}
