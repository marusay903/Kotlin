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
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class EditTodoViewModel(
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _todo = MutableStateFlow<Todo?>(null)
    val todo: StateFlow<Todo?> = _todo.asStateFlow()

    private val _isSaved = MutableStateFlow(false)
    val isSaved: StateFlow<Boolean> = _isSaved.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun changeTodo(updated: Todo) {
        _todo.value = updated
    }

    fun loadTodoById(todoId: String) {
        _todo.value = null
        viewModelScope.launch {
            try {
                val token = tokenManager.tokenFlow().firstOrNull()
                if (!token.isNullOrBlank()) {
                    _todo.value = RetrofitClient.todoService.getTodoById(
                        token = token,
                        id = todoId
                    )
                }
            } catch (ex: Exception) {
                Log.e("EditTodoViewModel", "Ошибка загрузки: ${ex.message}")
                _errorMessage.value = "Не удалось загрузить задачу"
            }
        }
    }

    fun saveTodo() {
        val currentTodo = _todo.value ?: return
        val todoId = currentTodo.id ?: return
        viewModelScope.launch {
            try {
                val token = tokenManager.tokenFlow().firstOrNull()
                if (!token.isNullOrBlank()) {
                    RetrofitClient.todoService.updateTodo(
                        token = token,
                        id = todoId,
                        request = currentTodo
                    )
                    _isSaved.value = true
                }
            } catch (ex: Exception) {
                Log.e("EditTodoViewModel", "Ошибка сохранения: ${ex.message}")
                _errorMessage.value = "Не удалось сохранить изменения"
            }
        }
    }

    fun resetStates() {
        _isSaved.value = false
        _errorMessage.value = null
    }
}
