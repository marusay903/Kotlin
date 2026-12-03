package com.example.myapplication.ui.theme.viewModule

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project_kozlova.ui.theme.service.TokenDataStore
import com.example.project_kozlova.data.Todo
import com.example.project_kozlova.ui.theme.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class EditTodoViewModel : ViewModel() {

    private val _todo = MutableStateFlow<Todo?>(null)
    val todo: StateFlow<Todo?> = _todo.asStateFlow()

    private val _isSaved = MutableStateFlow(false)
    val isSaved: StateFlow<Boolean> = _isSaved.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun changeTodo(todo: Todo) {
        _todo.value = todo
    }

    fun loadTodoById(todoId: String) {
        viewModelScope.launch {
            try {
                val savedToken = TokenDataStore.getToken()
                if (savedToken != null) {
                    val loadedTodo = RetrofitClient.todoService.getTodoById(
                        authHeader = savedToken,
                        id = todoId
                    )
                    _todo.value = loadedTodo
                }
            } catch (ex: Exception) {
                Log.e("ReviewTodoViewModule", "Ошибка загрузки задачи: ${ex.message}")
                _errorMessage.value = "Не удалось загрузить задачу"
            }
        }
    }

    fun saveTodo() {

        viewModelScope.launch {
            try {
                val savedToken = TokenDataStore.getToken()
                if (savedToken != null) {
                    RetrofitClient.todoService.updateTodo(
                        authHeader = savedToken,
                        id = _todo.value!!.id,
                        request = _todo.value!!
                    )
                    _isSaved.value = true
                }
            } catch (ex: Exception) {
                Log.e("ReviewTodoViewModule", "Ошибка сохранения: ${ex.message}")
                _errorMessage.value = "Не удалось сохранить изменения"
            }
        }
    }

    fun resetStates() {
        _isSaved.value = false
        _errorMessage.value = null
    }
}