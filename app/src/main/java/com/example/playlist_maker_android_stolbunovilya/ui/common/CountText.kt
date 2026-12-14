package com.example.playlist_maker_android_stolbunovilya.ui.common

fun formatTracksCount(count: Int): String = "$count ${tracksWord(count)}"

fun formatMinutesCount(minutes: Int): String = "$minutes ${minutesWord(minutes)}"

private fun tracksWord(count: Int): String = when {
    count % 100 in 11..14 -> "треков"
    count % 10 == 1 -> "трек"
    count % 10 in 2..4 -> "трека"
    else -> "треков"
}

private fun minutesWord(count: Int): String = when {
    count % 100 in 11..14 -> "минут"
    count % 10 == 1 -> "минута"
    count % 10 in 2..4 -> "минуты"
    else -> "минут"
}
