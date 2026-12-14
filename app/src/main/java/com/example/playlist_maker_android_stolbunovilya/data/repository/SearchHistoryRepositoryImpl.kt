package com.example.playlist_maker_android_stolbunovilya.data.repository

import com.example.playlist_maker_android_stolbunovilya.data.preferences.SearchHistoryPreferences
import com.example.playlist_maker_android_stolbunovilya.domain.api.SearchHistoryRepository

class SearchHistoryRepositoryImpl(
    private val searchHistoryPreferences: SearchHistoryPreferences
) : SearchHistoryRepository {
    override suspend fun getHistory() = searchHistoryPreferences.getEntries()
    override fun addToHistory(word: String) = searchHistoryPreferences.addEntry(word)
}
