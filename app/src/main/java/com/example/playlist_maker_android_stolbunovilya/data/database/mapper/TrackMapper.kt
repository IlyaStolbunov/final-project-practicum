package com.example.playlist_maker_android_stolbunovilya.data.database.mapper

import com.example.playlist_maker_android_stolbunovilya.data.database.entity.TrackEntity
import com.example.playlist_maker_android_stolbunovilya.domain.model.Track

fun TrackEntity.toTrack(): Track = Track(
    id = id,
    trackName = trackName,
    artistName = artistName,
    trackTime = trackTime,
    image = image,
    favorite = favorite
)

fun Track.toEntity(): TrackEntity = TrackEntity(
    id = id,
    trackName = trackName,
    artistName = artistName,
    trackTime = trackTime,
    image = image,
    favorite = favorite
)
