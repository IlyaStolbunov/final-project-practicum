package com.example.playlist_maker_android_stolbunovilya.data.database.mapper

import com.example.playlist_maker_android_stolbunovilya.data.database.model.PlaylistWithTracks
import com.example.playlist_maker_android_stolbunovilya.domain.model.Playlist

fun PlaylistWithTracks.toPlaylist(): Playlist = Playlist(
    id = playlist.id,
    name = playlist.name,
    description = playlist.description,
    coverImageUri = playlist.coverImageUri,
    tracks = tracks.map { it.toTrack() }
)
