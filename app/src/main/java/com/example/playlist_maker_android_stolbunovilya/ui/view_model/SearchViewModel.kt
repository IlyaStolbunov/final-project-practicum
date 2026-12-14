package com.example.playlist_maker_android_stolbunovilya.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlist_maker_android_stolbunovilya.domain.api.SearchHistoryRepository
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackRepository
import com.example.playlist_maker_android_stolbunovilya.domain.model.Resource
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class SearchState {
    object Initial : SearchState()
    object Searching : SearchState()
    data class Success(val foundList: List<Track>) : SearchState()
    object Fail : SearchState()
}

class SearchViewModel(
    private val trackRepository: TrackRepository,
    private val historyRepository: SearchHistoryRepository
) : ViewModel() {

    private var currentQuery = ""
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()

    private var searchJob: Job? = null
    private var debounceJob: Job? = null

    fun updateQuery(query: String) {
        currentQuery = query
        debounceJob?.cancel()
        if (query.isBlank()) {
            searchJob?.cancel()
            _searchScreenState.value = SearchState.Initial
            return
        }

        debounceJob = viewModelScope.launch {
            delay(SEARCH_DEBOUNCE_DELAY)
            performSearch(query.trim())
        }
    }

    fun searchNow() {
        debounceJob?.cancel()
        val request = currentQuery.trim()
        if (request.isNotEmpty()) {
            performSearch(request)
        }
    }

    fun retrySearch() = searchNow()

    private fun performSearch(request: String) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            _searchScreenState.value = SearchState.Searching

            val result = try {
                trackRepository.searchTracks(request)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Resource.Error<List<Track>>(e.message)
            }

            when (result) {
                is Resource.Success -> {
                    historyRepository.addToHistory(request)
                    _searchScreenState.value = SearchState.Success(result.data.orEmpty())
                }

                is Resource.Error -> {
                    _searchScreenState.value = SearchState.Fail
                }
            }
        }
    }

    suspend fun getHistoryList() = historyRepository.getHistory()

    private companion object {
        const val SEARCH_DEBOUNCE_DELAY = 1000L
    }
}
