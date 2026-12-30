package com.example.e_commerce.feature.auth.domain.usecase

import com.example.e_commerce.feature.auth.domain.entities.User
import com.example.e_commerce.feature.auth.domain.repositories.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke(
        name: String,
        email: String,
        phoneNumber: String,
        password: String,
        confirmPassword: String,
    ): Result<User> {
        val cleanName = name.trim()
        val cleanEmail = email.trim()
        val cleanPhone = phoneNumber.trim()
        if (cleanName.isBlank()) {
            return Result.failure(IllegalArgumentException("الاسم مطلوب"))
        }
        if (cleanEmail.isBlank() || !cleanEmail.contains("@")) {
            return Result.failure(IllegalArgumentException("أدخل بريدًا إلكترونيًا صحيحًا"))
        }
        if (!isValidPhone(cleanPhone)) {
            return Result.failure(IllegalArgumentException("أدخل رقم هاتف صحيحًا"))
        }
        if (password != confirmPassword) {
            return Result.failure(IllegalArgumentException("كلمتا المرور غير متطابقتين"))
        }
        if (password.length < 6) {
            return Result.failure(IllegalArgumentException("كلمة المرور يجب أن تكون 6 أحرف على الأقل"))
        }
        return repository.register(
            name = cleanName,
            email = cleanEmail,
            phoneNumber = cleanPhone,
            password = password,
            confirmPassword = confirmPassword
        )

    }

    private fun isValidPhone(phone: String): Boolean {
        val digitsOnly = phone.filter { it.isDigit() }
        return digitsOnly.length in 10..15
    }
}