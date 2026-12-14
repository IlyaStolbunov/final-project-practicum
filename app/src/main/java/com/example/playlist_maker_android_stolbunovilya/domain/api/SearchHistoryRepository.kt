package com.example.playlist_maker_android_stolbunovilya.domain.api

interface SearchHistoryRepository {
    suspend fun getHistory(): List<String>
    fun addToHistory(word: String)
}