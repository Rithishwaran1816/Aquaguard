package com.example.aquaguard.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aquaguard.data.model.User
import com.example.aquaguard.data.model.WaterIntake
import com.example.aquaguard.data.repository.UserRepository
import com.example.aquaguard.data.repository.WaterIntakeRepository
import com.example.aquaguard.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {
    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    fun signUp(name: String, email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = authRepository.signup(name, email, password)
            result.onSuccess {
                _authState.value = AuthState.Authenticated
            }.onFailure {
                _authState.value = AuthState.Error(it.message ?: "Signup failed")
            }
        }
    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = authRepository.login(email, password)
            result.onSuccess {
                _authState.value = AuthState.Authenticated
            }.onFailure {
                _authState.value = AuthState.Error(it.message ?: "Sign in failed")
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            authRepository.logout()
            _authState.value = AuthState.Idle
        }
    }

    fun clearError() {
        _authState.value = AuthState.Idle
    }
}

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    object Authenticated : AuthState()
    data class Error(val message: String) : AuthState()
}

class MainViewModel(
    private val userRepository: UserRepository
) : ViewModel() {
    var currentUser by mutableStateOf<User?>(null)
        private set

    init {
        loadUser()
    }

    private fun loadUser() {
        viewModelScope.launch {
            currentUser = userRepository.getCurrentUser()
        }
    }

    fun updateTarget(targetMl: Int) {
        viewModelScope.launch {
            userRepository.updateWaterTarget(targetMl)
            loadUser()
        }
    }
}

class WaterIntakeViewModel(
    private val waterRepository: WaterIntakeRepository
) : ViewModel() {
    var intakes by mutableStateOf<List<WaterIntake>>(emptyList())
        private set

    var totalIntakeMl by mutableStateOf(0)
        private set

    init {
        loadIntakes()
    }

    fun loadIntakes() {
        viewModelScope.launch {
            val list = waterRepository.getIntakeLogs()
            intakes = list
            totalIntakeMl = list.sumOf { it.amountMl }
        }
    }

    fun logWater(amountMl: Int) {
        viewModelScope.launch {
            waterRepository.logIntake(amountMl)
            loadIntakes()
        }
    }

    fun resetIntakes() {
        viewModelScope.launch {
            waterRepository.clearIntakes()
            loadIntakes()
        }
    }
}
