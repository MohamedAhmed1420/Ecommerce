package com.example.e_commerce.feature.auth.data.dto

import com.google.gson.annotations.SerializedName

data class AuthRequest(
    val name: String? = null,
    val email: String,
    val password: String,
    @SerializedName("rePassword")
    val confirmPassword: String? = null,
    val phone: String? = null,
)
