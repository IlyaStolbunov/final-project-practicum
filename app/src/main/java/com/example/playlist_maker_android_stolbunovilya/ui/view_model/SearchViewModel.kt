package com.example.playlist_maker_android_stolbunovilya.ui.view_model

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlist_maker_android_stolbunovilya.R
import com.example.playlist_maker_android_stolbunovilya.domain.api.SearchHistoryRepository
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackRepository
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

sealed class SearchState {
    object Initial : SearchState()
    object Searching : SearchState()
    data class Success(val foundList: List<Track>) : SearchState()
    data class Fail(
        @StringRes val errorResId: Int,
        val errorMessage: String? = null
    ) : SearchState()
}

class SearchViewModel(
    private val trackRepository: TrackRepository,
    private val historyRepository: SearchHistoryRepository
) : ViewModel() {
    private val _searchQuery = MutableStateFlow("")
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()

    private var searchJob: Job? = null

    init {
        viewModelScope.launch {
            _searchQuery
                .debounce(1000) // Задержка ввода
                .distinctUntilChanged()
                .collect { query ->
                    if (query.isNotEmpty()) {
                        performSearch(query)
                    } else {
                        _searchScreenState.value = SearchState.Initial
                    }
                }
        }
    }

    fun updateQuery(query: String) {
        _searchQuery.value = query
    }

    private fun performSearch(request: String) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            try {
                _searchScreenState.value = SearchState.Searching
                historyRepository.addToHistory(request)

                val list = withContext(Dispatchers.IO) {
                    trackRepository.searchTracks(expression = request)
                }

                _searchScreenState.value = SearchState.Success(foundList = list)

            } catch (e: Exception) {
                throw e
            } catch (e: Exception) {
                _searchScreenState.value = SearchState.Fail(R.string.search_error, e.message)
            }
        }
    }

    suspend fun getHistoryList() = historyRepository.getHistory()
}