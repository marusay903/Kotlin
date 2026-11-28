package com.example.project_kozlova.data


data class TodoResponse(
val items: List<Todo>,
val page: Int,
val perPage: Int,
val totalItems: Int,
val totalPages: Int
)

