package com.example.myapplication.ui.theme.viewModule

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project_kozlova.ui.theme.service.TokenDataStore
import com.example.project_kozlova.data.Todo
import com.example.project_kozlova.ui.theme.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TodoViewModel: ViewModel() {

    private val _todo = MutableStateFlow<List<Todo>>(listOf())
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    private val _updateSuccess = MutableStateFlow(false)
    val updateSuccess: StateFlow<Boolean> = _updateSuccess.asStateFlow()
    val todos: StateFlow<List<Todo>> = _todo
    fun getTodo() {
        viewModelScope.launch {
            try {

                // val auth = RetrofitClient.auth.login(loginRequest)

                // val todos = RetrofitClient.todos.getTodos(auth.token)
                //val token = auth.token
                //TokenDataStore.saveToken(token)
                //Log.d("TokenManager", "Токен успешно сохранен!")

                val savedToken = TokenDataStore.getToken()
                if (savedToken != null) {
                    val todos = RetrofitClient.todoService.getTodos(savedToken)

                    for (todo in todos.items)
                        Log.d(
                            "TodosViewModel", "id - ${todo.id}\n " +
                                    "todo - ${todo.todo}\n " +
                                    "completed -${todo.completed}\n " +
                                    "created - ${todo.created}\n " +
                                    "updated - ${todo.updated}"
                        )
                }
            }  catch (ex: Exception){ Log.e("TodoViewModule","${ex.message}") }
        }
    }
    fun loadTodo(){
        viewModelScope.launch {
            try {
                val savedToken = TokenDataStore.getToken()
                if (savedToken != null) {
                    val todos = RetrofitClient.todoService.getTodos(savedToken)
                    _todo.value = todos.items
                }
            }catch (ex: Exception){
                Log.e("viewModelScope", "${ex.message}")
            }
        }
    }

    fun resetUpdateState() {
        _updateSuccess.value = false
        _errorMessage.value = null
    }
}