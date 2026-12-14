package com.example.playlist_maker_android_stolbunovilya.ui.search

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playlist_maker_android_stolbunovilya.R
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.SearchState
import com.example.playlist_maker_android_stolbunovilya.ui.view_model.SearchViewModel

@Composable
fun SearchScreen(
    searchViewModel: SearchViewModel,
    navigateToDetailScreen: (Track) -> Unit,
    navigateBack: () -> Unit
) {
    val screenState by searchViewModel.searchScreenState.collectAsState()
    var text by rememberSaveable { mutableStateOf("") }
    var historyList by remember { mutableStateOf<List<String>>(emptyList()) }
    var isFocused by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    // Загружаем историю при старте
    LaunchedEffect(Unit) {
        searchViewModel.updateQuery(text)
        historyList = searchViewModel.getHistoryList()
    }

    // Обновляем историю при фокусе на пустом поле
    LaunchedEffect(isFocused, text) {
        if (isFocused && text.isEmpty()) {
            historyList = searchViewModel.getHistoryList()
        }
    }

    // Убираем клавиатуру после завершения поиска и обновляем историю при успехе
    LaunchedEffect(screenState) {
        when (screenState) {
            is SearchState.Success -> {
                focusManager.clearFocus()
                historyList = searchViewModel.getHistoryList()
            }

            is SearchState.Fail -> {
                focusManager.clearFocus()
            }

            else -> Unit
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().background(Color.White)
    ) {
        // Верхняя панель
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 4.dp, top = 16.dp, bottom = 16.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = navigateBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.back), tint = Color(0xFF1A1B22))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = stringResource(R.string.search), color = Color(0xFF1A1B22), fontSize = 22.sp)
        }

        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            OutlinedTextField(
                singleLine = true,
                modifier = Modifier.fillMaxWidth().onFocusChanged { isFocused = it.isFocused },
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    errorIndicatorColor = Color.Transparent,
                    focusedContainerColor = Color(0xFFE6E8EB),
                    unfocusedContainerColor = Color(0xFFE6E8EB)
                ),
                value = text,
                onValueChange = {
                    text = it
                    searchViewModel.updateQuery(it)
                },
                placeholder = { Text(stringResource(R.string.search), fontSize = 16.sp, color = Color.Gray) },
                leadingIcon = {
                    Icon(Icons.Filled.Search, tint = Color.Gray, contentDescription = stringResource(R.string.search))
                },
                trailingIcon = {
                    if (text.isNotEmpty()) {
                        IconButton(
                            onClick = {
                                text = ""
                                searchViewModel.updateQuery("")
                                keyboardController?.hide()
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Clear,
                                contentDescription = stringResource(R.string.clear_search)
                            )
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Search)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // История поиска
            if (isFocused && text.isEmpty() && historyList.isNotEmpty()) {
                HistoryRequests(
                    historyList = historyList,
                    onClick = {
                        text = it
                        searchViewModel.updateQuery(it)
                    }
                )
            }

            SearchResults(
                screenState = screenState,
                modifier = Modifier.padding(top = 16.dp),
                onTrackClick = navigateToDetailScreen,
                onRetry = searchViewModel::retrySearch
            )
        }
    }
}

@Composable
fun HistoryRequests(historyList: List<String>, onClick: (String) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
        items(historyList.size) { index ->
            Row(
                modifier = Modifier.fillMaxWidth().clickable { onClick(historyList[index]) }.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.History, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = historyList[index])
            }
        }
    }
}
