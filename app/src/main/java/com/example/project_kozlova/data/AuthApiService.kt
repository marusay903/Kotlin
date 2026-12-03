package com.example.project_kozlova.data

import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {
    @POST("users/auth-with-password")
    suspend fun login(@Body request: LoginQuest): AuthPassword

    @POST("users/records")
    suspend fun createUser(@Body userRecord: UserRecord): UserRecord
}