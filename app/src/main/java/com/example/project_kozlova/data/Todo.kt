package com.example.project_kozlova.data

data class Todo(
    val id:String?=null,
    val todo: String,
    val completed: Boolean,
    val created: String?=null,
    val updated: String?=null
)