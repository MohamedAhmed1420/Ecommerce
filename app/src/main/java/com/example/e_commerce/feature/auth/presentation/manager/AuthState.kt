package com.example.e_commerce.feature.auth.presentation.manager

import com.example.e_commerce.feature.auth.domain.entities.User

data class AuthState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null,
)
