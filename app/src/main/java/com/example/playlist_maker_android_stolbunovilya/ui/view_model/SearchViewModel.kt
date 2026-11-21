package com.example.playlist_maker_android_stolbunovilya.ui.view_model

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlist_maker_android_stolbunovilya.R
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackRepository
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class SearchState {
    object Initial: SearchState()
    object Searching: SearchState()
    data class Success(val foundList: List<Track>): SearchState()

    // ТЕПЕРЬ ТУТ ИДЕНТИФИКАТОР РЕСУРСА + ОПЦИОНАЛЬНОЕ СООБЩЕНИЕ ОБ ОШИБКЕ
    data class Fail(
        @StringRes val errorResId: Int,
        val errorMessage: String? = null
    ) : SearchState()
}

class SearchViewModel(
    private val trackRepository: TrackRepository
) : ViewModel() {
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()

    fun searchTracks(query: String) {
        viewModelScope.launch {
            _searchScreenState.value = SearchState.Searching
            try {
                val result = trackRepository.searchTracksContains(query)
                if (result.isNotEmpty()) {
                    _searchScreenState.value = SearchState.Success(result)
                } else {
                    _searchScreenState.value = SearchState.Fail(R.string.nothing_found)
                }
            } catch (e: Exception) {
                _searchScreenState.value = SearchState.Fail(R.string.search_error, e.message)
            }
        }
    }

    fun clearSearch() {
        _searchScreenState.value = SearchState.Initial
    }
}