package com.example.playlist_maker_android_stolbunovilya.data.database.entity

import androidx.room.Entity
import androidx.room.ColumnInfo
import androidx.room.PrimaryKey

@Entity(tableName = "playlists")
data class PlaylistEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String,
    val coverImageUri: String? = null,
    // Оставлено для совместимости с уже применённой схемой БД версии 2.
    @ColumnInfo(defaultValue = "0")
    val year: Int = 0
)
