package com.example.playlist_maker_android_stolbunovilya.ui.view_model

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.playlist_maker_android_stolbunovilya.domain.api.TrackSearchInteractor

class TrackViewModel(
    private val trackId: String,
    private val tracksInteractor: TrackSearchInteractor,
) : ViewModel() {

    init {
        Log.d("TEST", "init!: $trackId")
    }
}