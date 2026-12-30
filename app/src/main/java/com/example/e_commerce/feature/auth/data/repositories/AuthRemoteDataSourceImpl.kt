package com.example.e_commerce.feature.auth.data.repositories

import com.example.e_commerce.feature.auth.data.api.AuthService
import com.example.e_commerce.feature.auth.data.datasources.AuthRemoteDataSource
import com.example.e_commerce.feature.auth.data.dto.AuthRequest
import com.example.e_commerce.feature.auth.data.dto.AuthResponse
import javax.inject.Inject

class AuthRemoteDataSourceImpl @Inject constructor(
    private val authService: AuthService,
) : AuthRemoteDataSource {
    override suspend fun login(request: AuthRequest): AuthResponse =
        authService.signIn(request)

    override suspend fun register(request: AuthRequest): AuthResponse =
        authService.signUp(request)
}
