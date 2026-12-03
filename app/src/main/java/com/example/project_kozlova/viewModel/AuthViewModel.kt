package com.example.project_kozlova.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project_kozlova.data.UserRecord
import com.example.project_kozlova.ui.theme.RetrofitClient

import kotlinx.coroutines.launch


class AuthViewModel: ViewModel() {
    fun createUser(userRecord: UserRecord){
        viewModelScope.launch {
            try {
                val user = RetrofitClient.auth.createUser(userRecord = userRecord)
                Log.d("AuthViewModel","${user.email}, ${user.password}")
            }catch (ex: Exception){
                Log.e("AuthViewModel", "${ex.message}")
            }
        }
    }
}