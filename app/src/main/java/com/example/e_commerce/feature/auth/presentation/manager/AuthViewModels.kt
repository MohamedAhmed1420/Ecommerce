package com.example.e_commerce.feature.auth.presentation.manager

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.e_commerce.feature.auth.domain.usecase.LoginUseCase
import com.example.e_commerce.feature.auth.domain.usecase.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModels @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val registerUseCase: RegisterUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(AuthState())
    val uiState: StateFlow<AuthState> = _uiState.asStateFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null, isSuccess = false) }
            val result = loginUseCase(email, password)
            _uiState.update { state ->
                result.fold(
                    onSuccess = { state.copy(isLoading = false, user = it, isSuccess = true) },
                    onFailure = {
                        state.copy(isLoading = false, isSuccess = false, errorMessage = it.message)
                    },
                )
            }
        }
    }

    fun register(
        name: String,
        email: String,
        phoneNumber: String,
        password: String,
        confirmPassword: String,
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null, isSuccess = false) }
            val result = registerUseCase(name, email, phoneNumber, password, confirmPassword)
            _uiState.update { state ->
                result.fold(
                    onSuccess = { state.copy(isLoading = false, user = it, isSuccess = true) },
                    onFailure = {
                        state.copy(isLoading = false, isSuccess = false, errorMessage = it.message)
                    },
                )
            }
        }
    }

    fun clearResult() {
        _uiState.update { it.copy(isSuccess = false, errorMessage = null) }
    }
}
