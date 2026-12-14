package com.example.playlist_maker_android_stolbunovilya.ui.favorites

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playlist_maker_android_stolbunovilya.R
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import com.example.playlist_maker_android_stolbunovilya.ui.common.PlaylistTopBar
import com.example.playlist_maker_android_stolbunovilya.ui.search.TrackListItem
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.FavoritesViewModel

@Composable
fun FavoritesScreen(
    modifier: Modifier = Modifier,
    viewModel: FavoritesViewModel,
    navigateToTrack: (Track) -> Unit,
    navigateBack: () -> Unit
) {
    val favoriteList by viewModel.favoriteList.collectAsState(initial = emptyList())

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        PlaylistTopBar(
            title = stringResource(R.string.favorites),
            onBack = navigateBack
        )

        if (favoriteList.isEmpty()) {
            FavoritesEmptyState()
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(top = 12.dp)
            ) {
                items(favoriteList.size) { index ->
                    TrackListItem(
                        track = favoriteList[index],
                        onLongClick = {
                            viewModel.toggleFavorite(favoriteList[index], false)
                        },
                        onClick = {
                            navigateToTrack(favoriteList[index])
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun FavoritesEmptyState() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(154.dp))
        Icon(
            painter = painterResource(id = R.drawable.ic_search_nothing_found),
            contentDescription = null,
            modifier = Modifier.size(120.dp),
            tint = Color.Unspecified
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.favorites_empty),
            color = Color.Black,
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )
    }
}
