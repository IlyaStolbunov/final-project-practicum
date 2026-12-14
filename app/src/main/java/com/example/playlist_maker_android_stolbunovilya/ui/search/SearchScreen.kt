package com.example.playlist_maker_android_stolbunovilya.ui.search

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playlist_maker_android_stolbunovilya.R
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track
import com.example.playlist_maker_android_stolbunovilya.ui.common.PlaylistTopBar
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
    val focusRequester = remember { FocusRequester() }
    val interactionSource = remember { MutableInteractionSource() }
    val searchIconInteractionSource = remember { MutableInteractionSource() }

    LaunchedEffect(Unit) {
        searchViewModel.updateQuery(text)
        historyList = searchViewModel.getHistoryList()
    }

    LaunchedEffect(isFocused, text) {
        if (isFocused && text.isEmpty()) {
            historyList = searchViewModel.getHistoryList()
        }
    }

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

    val showHistory = isFocused && text.isEmpty() && historyList.isNotEmpty()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        PlaylistTopBar(
            title = stringResource(R.string.search),
            onBack = navigateBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFE6E8EB))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(36.dp)
                        .clickable(
                            interactionSource = interactionSource,
                            indication = null
                        ) {
                            focusRequester.requestFocus()
                        }
                        .padding(start = 12.dp, end = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = stringResource(R.string.search),
                        tint = Color(0xFFAEAFB4),
                        modifier = Modifier
                            .size(18.dp)
                            .clickable(
                                interactionSource = searchIconInteractionSource,
                                indication = null
                            ) {
                                if (text.isNotBlank()) {
                                    keyboardController?.hide()
                                    searchViewModel.searchNow()
                                } else {
                                    focusRequester.requestFocus()
                                }
                            }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    BasicTextField(
                        value = text,
                        onValueChange = {
                            text = it
                            searchViewModel.updateQuery(it)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(36.dp)
                            .focusRequester(focusRequester)
                            .onFocusChanged { isFocused = it.isFocused },
                        singleLine = true,
                        textStyle = TextStyle(
                            fontSize = 16.sp,
                            color = Color(0xFF1A1B22)
                        ),
                        cursorBrush = SolidColor(Color(0xFF3F8AE0)),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Search
                        ),
                        keyboardActions = KeyboardActions(
                            onSearch = {
                                keyboardController?.hide()
                                searchViewModel.searchNow()
                            }
                        )
                    ) { innerTextField ->
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            if (text.isEmpty()) {
                                Text(
                                    text = stringResource(R.string.search),
                                    fontSize = 16.sp,
                                    color = Color(0xFFAEAFB4)
                                )
                            }
                            innerTextField()
                        }
                    }
                    if (text.isNotEmpty()) {
                        IconButton(
                            onClick = {
                                text = ""
                                searchViewModel.updateQuery("")
                                keyboardController?.hide()
                            },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Clear,
                                contentDescription = stringResource(R.string.clear_search),
                                tint = Color(0xFFAEAFB4),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                if (showHistory) {
                    HorizontalDivider(
                        thickness = 1.dp,
                        color = Color(0xFFCACCCF)
                    )
                    HistoryRequests(
                        historyList = historyList,
                        onClick = {
                            text = it
                            searchViewModel.updateQuery(it)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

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
    Column(modifier = Modifier.fillMaxWidth()) {
        historyList.forEach { history ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(41.dp)
                    .clickable { onClick(history) }
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.History,
                    contentDescription = null,
                    tint = Color(0xFFAEAFB4),
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = history,
                    color = Color(0xFF1A1B22),
                    fontSize = 16.sp
                )
            }
        }
    }
}
