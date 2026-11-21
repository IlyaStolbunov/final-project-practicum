package com.example.playlist_maker_android_stolbunovilya.ui.playlist

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.gson.Gson
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import com.example.playlist_maker_android_stolbunovilya.ui.main.MainScreen
import com.example.playlist_maker_android_stolbunovilya.ui.search.DetailsScreen
import com.example.playlist_maker_android_stolbunovilya.ui.search.SearchScreen
import com.example.playlist_maker_android_stolbunovilya.ui.setting.SettingsScreen
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.SearchViewModel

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
                // Исправлено под старые названия параметров в MainScreen
                onSearchClick = { navController.navigate("search") },
                onSettingsClick = { navController.navigate("setting") }
            )
        }

        composable(route = "search") {
            SearchScreen(
                searchViewModel = searchViewModel,
                navigateToDetailScreen = { track ->
                    // ВАЖНО: Обязательно экранируем JSON, иначе приложение упадет
                    // из-за спецсимволов (кавычек, скобок) в строке навигации
                    val trackJson = Uri.encode(gson.toJson(track))
                    navController.navigate("details/$trackJson")
                },
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(route = "details/{trackJson}") { backStackEntry ->
            val trackJson = backStackEntry.arguments?.getString("trackJson")
            if (trackJson != null) {
                val track = gson.fromJson(trackJson, Track::class.java)
                DetailsScreen(track = track)
            }
        }

        composable(route = "setting") {
            SettingsScreen(
                // Исправлено под старые названия параметров в SettingsScreen
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}