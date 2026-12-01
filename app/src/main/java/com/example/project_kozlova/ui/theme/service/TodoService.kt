package com.example.project_kozlova.ui.theme.service

import com.example.project_kozlova.data.Todo
import com.example.project_kozlova.data.TodoResponce
import com.example.project_kozlova.ui.theme.RetrofitClient
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.Path

interface TodoService {
    @GET("todos/records")
    suspend fun getTodos(@Header("Authorization")token: String): TodoResponce

    @GET("todos/records/{id}")
    suspend fun getTodoById(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): Todo

    @PATCH("todos/records/{id}")
    suspend fun updateTodo(
        @Header("Authorization") token: String,
        @Path("id") id: String,
        @Body request: Todo
    ): Todo
}