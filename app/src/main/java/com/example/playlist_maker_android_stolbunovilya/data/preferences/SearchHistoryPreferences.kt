package com.example.playlist_maker_android_stolbunovilya.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class SearchHistoryPreferences(
    private val dataStore: DataStore<Preferences>,
    private val coroutineScope: CoroutineScope = CoroutineScope(
        CoroutineName("search-history-preferences") + SupervisorJob()
    )
) {
    fun addEntry(word: String) {
        val entry = word.trim()
        if (entry.isEmpty()) {
            return
        }

        coroutineScope.launch {
            dataStore.edit { preferences ->
                val historyString = preferences[historyKey].orEmpty()
                val history = historyString
                    .split(SEPARATOR)
                    .filter { it.isNotEmpty() }
                    .toMutableList()

                history.remove(entry)
                history.add(0, entry)

                preferences[historyKey] = history
                    .take(MAX_ENTRIES)
                    .joinToString(SEPARATOR)
            }
        }
    }

    suspend fun getEntries(): List<String> {
        val historyString = dataStore.data.first()[historyKey].orEmpty()
        if (historyString.isEmpty()) {
            return emptyList()
        }

        return historyString
            .split(SEPARATOR)
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .distinct()
    }

    private companion object {
        val historyKey = stringPreferencesKey("search_history")
        const val SEPARATOR = "\u001F"
        const val MAX_ENTRIES = 10
    }
}
