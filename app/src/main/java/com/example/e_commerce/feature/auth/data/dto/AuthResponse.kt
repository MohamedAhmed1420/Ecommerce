package com.example.e_commerce.feature.auth.data.dto

data class AuthResponse(
    val message: String? = null,
    val user: UserDto? = null,
    val token: String? = null,
)
