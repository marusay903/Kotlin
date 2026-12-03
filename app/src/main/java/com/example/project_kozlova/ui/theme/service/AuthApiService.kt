package com.example.project_kozlova.ui.theme.service

import com.example.project_kozlova.data.AuthPassword
import com.example.project_kozlova.data.LoginQuest
import com.example.project_kozlova.data.UserRecord
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthApiService {
    @POST("users/auth-with-password")
    suspend fun login(@Body request: LoginQuest): AuthPassword

    @POST("users/records")
    suspend fun createUser(@Body userRecord: UserRecord): UserRecord
}