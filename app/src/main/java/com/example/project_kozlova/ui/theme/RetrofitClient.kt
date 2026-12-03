package com.example.project_kozlova.ui.theme

import com.example.project_kozlova.ui.theme.service.AuthApiService
import com.example.project_kozlova.ui.theme.service.AuthService
import com.example.project_kozlova.ui.theme.service.PostService
import com.example.project_kozlova.ui.theme.service.ProductService
import com.example.project_kozlova.ui.theme.service.RecipesService
import com.example.project_kozlova.ui.theme.service.TodoService
import com.example.project_kozlova.ui.theme.service.UserService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.net.InetSocketAddress
import java.net.Proxy


object RetrofitClient {
    private val loggingInterceptor= HttpLoggingInterceptor().apply {
        level= HttpLoggingInterceptor.Level.BODY
    }
    val proxy= Proxy(Proxy.Type.HTTP, InetSocketAddress("10.207.106.59", 3128))

    val okHttpClient= OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .proxy(proxy)
        .build()

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://dummyjson.com/")
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    val api = Retrofit.Builder()
        .baseUrl("http://10.207.106.59:8090/api/collections/")
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    val productService: ProductService=retrofit.create(ProductService::class.java)
    val auth: AuthApiService = retrofit.create(AuthApiService::class.java)
    val recipesService: RecipesService=retrofit.create(RecipesService::class.java)
    val userService: UserService = retrofit.create(UserService::class.java) as UserService
    val postService: PostService=retrofit.create(PostService::class.java)
    val apiuser: UserService = retrofit.create(UserService:: class.java)
    val todoService: TodoService=api.create(TodoService::class.java)
    val authService: AuthService=api.create(AuthService::class.java)

}