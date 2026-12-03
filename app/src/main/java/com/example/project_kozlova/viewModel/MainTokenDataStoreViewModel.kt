package com.example.project_kozlova.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project_kozlova.data.PostData
import com.example.project_kozlova.ui.theme.service.DataRepository
import kotlinx.coroutines.launch

data class MainTokenDataStoreViewModel(private val repository: DataRepository) : ViewModel() {

    fun authenticateAndPost() {
        viewModelScope.launch {
            repository.fetchAndSaveToken()

            val result = repository.sendSecurePost(
                PostData(title = "Hello", body = "World")
            )

            result.onSuccess {

            }.onFailure {

            }
        }
    }
}