package com.example.playlist_maker_android_stolbunovilya.ui.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.SearchState
import androidx.compose.ui.unit.dp
import com.example.playlist_maker_android_stolbunovilya.R

@Composable
fun SearchResults(
    screenState: SearchState,
    modifier: Modifier,
    onTrackClick: (Track) -> Unit,
    onRetry: () -> Unit
) {
    when (screenState) {
        is SearchState.Initial -> {
        }

        is SearchState.Searching -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Color(0xFF3772E7))
            }
        }

        is SearchState.Success -> {
            val tracks = screenState.foundList
            if (tracks.isEmpty()) {
                InformerState(
                    titleText = stringResource(R.string.nothing_found),
                    subtitleText = null,
                    imageResId = R.drawable.ic_search_nothing_found
                )
            } else {
                LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(tracks.size) { index ->
                        TrackListItem(
                            track = tracks[index],
                            onClick = { onTrackClick(tracks[index]) }
                        )
                    }
                }
            }
        }

        is SearchState.Fail -> {
            InformerState(
                titleText = stringResource(R.string.server_error),
                subtitleText = stringResource(R.string.check_connection),
                imageResId = R.drawable.ic_search_no_internet,
                buttonText = stringResource(R.string.refresh),
                onButtonClick = onRetry
            )
        }
    }
}
