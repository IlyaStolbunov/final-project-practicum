package com.example.playlist_maker_android_stolbunovilya.data.network

import com.example.playlist_maker_android_stolbunovilya.data.NetworkClient
import com.example.playlist_maker_android_stolbunovilya.data.dto.BaseResponse
import com.example.playlist_maker_android_stolbunovilya.data.dto.TrackSearchResponse

class NetworkClientImpl : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return TrackSearchResponse(listOf())
    }
}