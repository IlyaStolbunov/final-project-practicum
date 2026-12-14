package com.example.playlist_maker_android_stolbunovilya.ui.playlist

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.google.gson.Gson
import com.example.playlist_maker_android_stolbunovilya.ui.favorites.FavoritesScreen
import com.example.playlist_maker_android_stolbunovilya.ui.main.MainScreen
import com.example.playlist_maker_android_stolbunovilya.ui.search.DetailsScreen
import com.example.playlist_maker_android_stolbunovilya.ui.search.SearchScreen
import com.example.playlist_maker_android_stolbunovilya.ui.setting.SettingsScreen
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.PlaylistsViewModel
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.FavoritesViewModel
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.PlaylistViewModel
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.SearchViewModel
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.TrackViewModel
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.NewPlaylistViewModel
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun PlaylistHost(
    modifier: Modifier = Modifier,
    startDestination: String = "main",
    navController: NavHostController,
    gson: Gson,
    searchViewModel: SearchViewModel
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = "main") {
            MainScreen(
                onSearchClick = { navController.navigate("search") },
                onSettingsClick = { navController.navigate("setting") },
                onPlaylistsClick = { navController.navigate("playlists") },
                onFavoritesClick = { navController.navigate("favorites") }
            )
        }

        composable(route = "search") {
            SearchScreen(
                searchViewModel = searchViewModel,
                navigateToDetailScreen = { track ->
                    val trackJson = Uri.encode(gson.toJson(track))
                    navController.navigate("details/$trackJson")
                },
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(route = "playlists") {
            val playlistsViewModel: PlaylistsViewModel = koinViewModel()
            PlaylistsScreen(
                viewModel = playlistsViewModel,
                onAddClick = { navController.navigate("new_playlist") },
                navigateToPlaylist = { playlistId ->
                    navController.navigate("playlist/$playlistId")
                },
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(route = "new_playlist") {
            val newPlaylistViewModel: NewPlaylistViewModel = koinViewModel()
            NewPlaylistScreen(
                viewModel = newPlaylistViewModel,
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "playlist/{playlistId}",
            arguments = listOf(
                navArgument("playlistId") {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->
            val playlistId = backStackEntry.arguments?.getLong("playlistId") ?: 0L
            val playlistViewModel: PlaylistViewModel = koinViewModel { parametersOf(playlistId) }
            PlaylistScreen(
                playlistViewModel = playlistViewModel,
                navigateToTrack = { track ->
                    val trackJson = Uri.encode(gson.toJson(track))
                    navController.navigate("details/$trackJson")
                },
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(route = "details/{trackJson}") { backStackEntry ->
            val trackJson = backStackEntry.arguments?.getString("trackJson") ?: ""
            val trackViewModel: TrackViewModel = koinViewModel { parametersOf(trackJson) }
            DetailsScreen(viewModel = trackViewModel, navigateBack = { navController.popBackStack() })
        }

        composable(route = "favorites") {
            val favoritesViewModel: FavoritesViewModel = koinViewModel()
            FavoritesScreen(
                viewModel = favoritesViewModel,
                navigateToTrack = { track ->
                    val trackJson = Uri.encode(gson.toJson(track))
                    navController.navigate("details/$trackJson")
                },
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(route = "setting") {
            SettingsScreen(onBackClick = { navController.popBackStack() })
        }
    }
}
