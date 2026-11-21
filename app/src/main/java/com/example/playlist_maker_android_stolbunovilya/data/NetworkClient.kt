package com.example.playlist_maker_android_stolbunovilya.data

import com.example.playlist_maker_android_stolbunovilya.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}