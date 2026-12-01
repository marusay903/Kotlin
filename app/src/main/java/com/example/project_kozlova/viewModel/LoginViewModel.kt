package com.example.project_kozlova.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project_kozlova.data.AuthRequest
import com.example.project_kozlova.data.TokenManager
import com.example.project_kozlova.ui.theme.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
// Состояния экрана
sealed class LoginUiState {
    object Idle : LoginUiState()
    object Loading : LoginUiState()
    object Success : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}
class LoginViewModel(val tokenManager: TokenManager,
                     val todoViewModel: TodoViewModel)
                    : ViewModel() {
    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun login(authRequest: AuthRequest) {
        viewModelScope.launch {
            try {
                val authResponce = RetrofitClient.authService.authWidthPassword(authRequest)
                tokenManager.saveToken(authResponce.token)
                todoViewModel.getTodos()
                _uiState.value = LoginUiState.Success
            } catch (ex: Exception) {
                Log.d("LoginViewModel", "${ex.message}")
                _uiState.value = LoginUiState.Error("Неверный логин или пароль")
            }

            }
        }
    fun clearError() {
        if (_uiState.value is LoginUiState.Error) {
            _uiState.value = LoginUiState.Idle
        }
    }
}