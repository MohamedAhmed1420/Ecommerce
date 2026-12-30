package com.example.e_commerce.feature.auth.data.datasources

import com.example.e_commerce.feature.auth.data.dto.AuthRequest
import com.example.e_commerce.feature.auth.data.dto.AuthResponse

interface AuthRemoteDataSource {
    suspend fun login(request: AuthRequest): AuthResponse
    suspend fun register(request: AuthRequest): AuthResponse
}
