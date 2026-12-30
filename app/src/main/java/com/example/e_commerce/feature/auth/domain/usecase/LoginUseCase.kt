package com.example.e_commerce.feature.auth.domain.usecase

import com.example.e_commerce.feature.auth.domain.entities.User
import com.example.e_commerce.feature.auth.domain.repositories.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
   suspend operator fun invoke(email: String, password: String): Result<User>{
        if (email.isBlank()||password.isBlank()){
            return Result.failure(IllegalAccessException("البريد الإلكتروني وكلمة المرور مطلوبان"))
        }
        return repository.login( email.trim(), password)
    }
}