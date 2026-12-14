package com.example.playlist_maker_android_stolbunovilya.data.database.model

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import com.example.playlist_maker_android_stolbunovilya.data.database.entity.PlaylistEntity
import com.example.playlist_maker_android_stolbunovilya.data.database.entity.PlaylistTrackEntity
import com.example.playlist_maker_android_stolbunovilya.data.database.entity.TrackEntity

data class PlaylistWithTracks(
    @Embedded
    val playlist: PlaylistEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = PlaylistTrackEntity::class,
            parentColumn = "playlistId",
            entityColumn = "trackId"
        )
    )
    val tracks: List<TrackEntity>
)
