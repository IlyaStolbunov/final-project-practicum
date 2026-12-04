package com.example.playlist_maker_android_stolbunovilya.data.network

import com.example.playlist_maker_android_stolbunovilya.data.DatabaseMock
import com.example.playlist_maker_android_stolbunovilya.domain.api.SearchHistoryRepository

class SearchHistoryRepositoryImpl(private val database: DatabaseMock) : SearchHistoryRepository {
    override suspend fun getHistory() = database.getHistory()
    override fun addToHistory(word: String) = database.addToHistory(word)
}