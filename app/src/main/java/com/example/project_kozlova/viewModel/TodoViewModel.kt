package com.example.project_kozlova.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project_kozlova.data.Todo
import com.example.project_kozlova.data.TokenManager
import com.example.project_kozlova.ui.theme.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch


//class TodoViewModel(val tokenManager: TokenManager): ViewModel() {
    // pr19: fun getTodos() {
    //  viewModelScope.launch {
    //  try {
//                val token=tokenManager.tokenFlow().first()
//                token?.let{
//                    val todoResponce = RetrofitClient.todoService.getTodos(token)
//                    for (item in todoResponce.items) {
//                        Log.d("TodoViewModel", "id: ${item.id} todo: ${item.todo}")
//                }
//                }
//            } catch (ex: Exception) {
//                Log.d("TodoViewModel", "${ex.message}")
//            }
//        }
//    }
    //pr20:
    class TodoViewModel(
        private val tokenManager: TokenManager? = null,
        initialTodos: List<Todo> = emptyList()
    ) : ViewModel() {

        private val _todos = MutableStateFlow<List<Todo>>(initialTodos)
        val todos: StateFlow<List<Todo>> = _todos.asStateFlow()

        fun getTodos() {
            val manager = tokenManager ?: return
            viewModelScope.launch {
                try {
                    val token = manager.tokenFlow().first()
                    token?.let {
                        val todoResponce = RetrofitClient.todoService.getTodos(it)
                        _todos.value = todoResponce.items
                    }
                } catch (ex: Exception) {
                    Log.d("TodoViewModel", "Ошибка загрузки: ${ex.message}")
                }
            }
        }

        fun onCheckedChange(todo: Todo, newValue: Boolean) {
            _todos.value = _todos.value.map {
                if (it.id == todo.id) it.copy(completed = newValue) else it
            }
        }
    }
