package com.example.playlist_maker_android_stolbunovilya.ui.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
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
    onTrackClick: (Track) -> Unit
) {
    when (screenState) {
        is SearchState.Initial -> {
        }

        is SearchState.Searching -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is SearchState.Success -> {
            val tracks = screenState.foundList
            if (tracks.isEmpty()) {
                InformerState(stringResource(R.string.nothing_found))
            } else {
                LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(tracks.size) { index ->
                        TrackListItem(
                            track = tracks[index],
                            onClick = { onTrackClick(tracks[index]) }
                        )
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = Color(0xFFE6E8EB) // Светло-серый цвет из макета
                        )
                    }
                }
            }
        }

        is SearchState.Fail -> {
            val errorTitle = if (screenState.errorMessage != null) {
                stringResource(id = screenState.errorResId, screenState.errorMessage)
            } else {
                stringResource(id = screenState.errorResId)
            }

            InformerState(
                titleText = errorTitle,
                subtitleText = stringResource(R.string.check_connection)
            )
        }
    }
}