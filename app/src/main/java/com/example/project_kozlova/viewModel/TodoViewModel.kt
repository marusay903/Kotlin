package com.example.project_kozlova.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project_kozlova.data.TokenManager
import com.example.project_kozlova.ui.theme.RetrofitClient
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch


class TodoViewModel(val tokenManager: TokenManager): ViewModel() {
    fun getTodos() {
        viewModelScope.launch {
            try {
                val token=tokenManager.tokenFlow().first()
                token?.let{
                    val todoResponce = RetrofitClient.todoService.getTodos(token)
                    for (item in todoResponce.items) {
                        Log.d("TodoViewModel", "id: ${item.id} todo: ${item.todo}")
                }
                }
            } catch (ex: Exception) {
                Log.d("TodoViewModel", "${ex.message}")
            }
        }
    }
}