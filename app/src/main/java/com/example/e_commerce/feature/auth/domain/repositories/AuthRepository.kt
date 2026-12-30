package com.example.e_commerce.feature.auth.domain.repositories

import com.example.e_commerce.feature.auth.domain.entities.User

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<User>

    suspend fun register(
        name: String,
        email: String,
        phoneNumber: String,
        password: String,
        confirmPassword: String,
    ): Result<User>
    suspend fun logout()
    fun getCurrentUser(): User?
}