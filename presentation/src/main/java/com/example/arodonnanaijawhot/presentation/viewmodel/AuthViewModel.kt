package com.example.arodonnanaijawhot.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.arodonnanaijawhot.core.util.Result
import com.example.arodonnanaijawhot.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

/**
 * ViewModel for authentication flows (login and signup).
 */
@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _authStateFlow = MutableStateFlow<AuthState>(AuthState.Idle)
    val authStateFlow: StateFlow<AuthState> = _authStateFlow.asStateFlow()

    private val _tokenFlow = MutableStateFlow<String>("")
    val tokenFlow: StateFlow<String> = _tokenFlow.asStateFlow()

    private val _errorMessageFlow = MutableStateFlow("")
    val errorMessageFlow: StateFlow<String> = _errorMessageFlow.asStateFlow()

    /**
     * Performs user login.
     */
    fun login(email: String, password: String) {
        viewModelScope.launch {
            _authStateFlow.value = AuthState.Loading
            _errorMessageFlow.value = ""

            when (val result = authRepository.login(email, password)) {
                is Result.Success -> {
                    _tokenFlow.value = result.data
                    _authStateFlow.value = AuthState.Authenticated
                    Timber.d("Login successful")
                }

                is Result.Error -> {
                    _authStateFlow.value = AuthState.Unauthenticated
                    _errorMessageFlow.value = result.exception.message ?: "Login failed"
                    Timber.e(result.exception, "Login failed")
                }

                is Result.Loading -> {}
            }
        }
    }

    /**
     * Performs user signup.
     */
    fun signUp(email: String, password: String, displayName: String) {
        viewModelScope.launch {
            _authStateFlow.value = AuthState.Loading
            _errorMessageFlow.value = ""

            when (val result = authRepository.signUp(email, password, displayName)) {
                is Result.Success -> {
                    _tokenFlow.value = result.data
                    _authStateFlow.value = AuthState.Authenticated
                    Timber.d("Signup successful")
                }

                is Result.Error -> {
                    _authStateFlow.value = AuthState.Unauthenticated
                    _errorMessageFlow.value = result.exception.message ?: "Signup failed"
                    Timber.e(result.exception, "Signup failed")
                }

                is Result.Loading -> {}
            }
        }
    }

    /**
     * Logs out the user.
     */
    fun logout() {
        _tokenFlow.value = ""
        _authStateFlow.value = AuthState.Unauthenticated
        Timber.d("User logged out")
    }

    /**
     * Clears the error message.
     */
    fun clearError() {
        _errorMessageFlow.value = ""
    }
}

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    object Authenticated : AuthState()
    object Unauthenticated : AuthState()
}
