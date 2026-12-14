package com.example.playlist_maker_android_stolbunovilya.data.network

import com.example.playlist_maker_android_stolbunovilya.data.dto.TracksSearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ITunesApiService {
    @GET("search")
    suspend fun searchTracks(
        @Query("term") query: String,
        @Query("media") media: String,
        @Query("entity") entity: String,
        @Query("limit") limit: Int
    ): TracksSearchResponse
}
