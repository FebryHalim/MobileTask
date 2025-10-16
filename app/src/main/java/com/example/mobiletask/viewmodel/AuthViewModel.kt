package com.example.mobiletask.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import android.content.Context
import com.example.mobiletask.local.UserEntity
import com.example.mobiletask.repository.AuthRepository

class AuthViewModel(private val repo: AuthRepository): ViewModel() {
    private val _user = MutableStateFlow<UserEntity?>(null)
    val user: StateFlow<UserEntity?> = _user

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            val res = repo.register(name, email, password)
            res.onSuccess {
                _error.value = null
            }.onFailure {
                _error.value = it.message
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val res = repo.login(email, password)
            res.onSuccess {
                _user.value = it
                _error.value = null
            }.onFailure {
                _error.value = it.message
            }
        }
    }

    fun setUser(u: UserEntity?) { _user.value = u }
}
