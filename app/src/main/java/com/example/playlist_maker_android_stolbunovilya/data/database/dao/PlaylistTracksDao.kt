package com.example.playlist_maker_android_stolbunovilya.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.playlist_maker_android_stolbunovilya.data.database.entity.PlaylistTrackEntity
import com.example.playlist_maker_android_stolbunovilya.data.database.entity.TrackEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlaylistTracksDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTrackToPlaylist(track: PlaylistTrackEntity)

    @Query("DELETE FROM playlist_tracks WHERE playlistId = :playlistId AND trackId = :trackId")
    suspend fun removeTrackFromPlaylist(playlistId: Long, trackId: Long)

    @Query(
        "SELECT tracks.* FROM tracks " +
            "INNER JOIN playlist_tracks ON tracks.id = playlist_tracks.trackId " +
            "WHERE playlist_tracks.playlistId = :playlistId"
    )
    fun getTracksForPlaylist(playlistId: Long): Flow<List<TrackEntity>>
}
