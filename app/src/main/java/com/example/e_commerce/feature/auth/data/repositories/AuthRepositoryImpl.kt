package com.example.e_commerce.feature.auth.data.repositories

import com.example.e_commerce.feature.auth.data.datasources.AuthRemoteDataSource
import com.example.e_commerce.feature.auth.data.datasources.AuthSessionStore
import com.example.e_commerce.feature.auth.data.dto.AuthRequest
import com.example.e_commerce.feature.auth.data.dto.AuthResponse
import com.example.e_commerce.feature.auth.domain.entities.User
import com.example.e_commerce.feature.auth.domain.repositories.AuthRepository
import com.google.gson.JsonParser
import java.io.IOException
import javax.inject.Inject
import retrofit2.HttpException

class AuthRepositoryImpl @Inject constructor(
    private val remoteDataSource: AuthRemoteDataSource,
    private val sessionStore: AuthSessionStore,
) : AuthRepository {
    override suspend fun login(email: String, password: String): Result<User> =
        authenticate {
            remoteDataSource.login(AuthRequest(email = email, password = password))
        }

    override suspend fun register(
        name: String,
        email: String,
        phoneNumber: String,
        password: String,
        confirmPassword: String,
    ): Result<User> = authenticate {
        remoteDataSource.register(
            AuthRequest(
                name = name,
                email = email,
                password = password,
                confirmPassword = confirmPassword,
                phone = phoneNumber,
            ),
        )
    }

    override suspend fun logout() {
        sessionStore.clear()
    }

    override fun getCurrentUser(): User? = sessionStore.user()?.toDomain()

    private suspend fun authenticate(
        request: suspend () -> AuthResponse,
    ): Result<User> = try {
        val response = request()
        val user = response.user
            ?: return Result.failure(IllegalStateException("استجابة الحساب غير مكتملة"))
        val token = response.token
            ?: return Result.failure(IllegalStateException("لم يتم استلام رمز تسجيل الدخول"))

        sessionStore.save(token, user)
        Result.success(user.toDomain())
    } catch (exception: HttpException) {
        Result.failure(Exception(readApiMessage(exception)))
    } catch (exception: IOException) {
        Result.failure(Exception("تعذر الاتصال بالخادم، تحقق من الإنترنت"))
    } catch (exception: Exception) {
        Result.failure(exception)
    }

    private fun readApiMessage(exception: HttpException): String {
        val body = runCatching { exception.response()?.errorBody()?.string() }.getOrNull()
            ?: return "تعذر إتمام الطلب (" + exception.code() + ")"
        val message = runCatching {
            JsonParser.parseString(body).asJsonObject.get("message")?.let { value ->
                if (value.isJsonPrimitive) value.asString else value.toString()
            }
        }.getOrNull()
        return message?.takeIf { it.isNotBlank() }
            ?: "تعذر إتمام الطلب (" + exception.code() + ")"
    }
}
