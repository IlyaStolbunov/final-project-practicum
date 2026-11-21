package com.example.playlist_maker_android_stolbunovilya.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.playlist_maker_android_stolbunovilya.ui.theme.PlaylistmakerandroidStolbunovIlyaTheme
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.TrackViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.parameter.parametersOf

class TrackActivity : ComponentActivity() {
    private val viewModel: TrackViewModel by viewModel { parametersOf("123") }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaylistmakerandroidStolbunovIlyaTheme {
                viewModel
            }
        }
    }
}