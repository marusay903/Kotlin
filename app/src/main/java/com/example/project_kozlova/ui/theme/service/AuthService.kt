package com.example.project_kozlova.ui.theme.service

import com.example.project_kozlova.data.AuthRequest
import com.example.project_kozlova.data.AuthResponce
import com.example.project_kozlova.data.Profile
import okhttp3.Request
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path

interface AuthService {
    @POST("users/auth-with-password")
    suspend fun authWidthPassword(@Body authRequest: AuthRequest): AuthResponce

    @GET("users/records/{id}")
    suspend fun getProfile(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): Profile
}