package com.example.e_commerce.feature.auth.data.api

import com.example.e_commerce.feature.auth.data.dto.AuthRequest
import com.example.e_commerce.feature.auth.data.dto.AuthResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {
    @POST("api/v1/auth/signin")
    suspend fun signIn(@Body request: AuthRequest): AuthResponse

    @POST("api/v1/auth/signup")
    suspend fun signUp(@Body request: AuthRequest): AuthResponse
}
