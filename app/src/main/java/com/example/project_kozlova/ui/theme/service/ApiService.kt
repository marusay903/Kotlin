package com.example.project_kozlova.ui.theme.service

import com.example.project_kozlova.data.PostData
import com.example.project_kozlova.data.TokenResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("auth/token")
    suspend fun getToken(): TokenResponse

    @POST("data")
    suspend fun postData(@Body data: PostData): retrofit2.Response<Unit>
}