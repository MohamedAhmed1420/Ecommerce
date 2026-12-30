package com.example.e_commerce.feature.auth.data.datasources

import android.content.Context
import com.example.e_commerce.feature.auth.data.dto.UserDto
import com.google.gson.Gson
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthSessionStore @Inject constructor(
    @ApplicationContext context: Context,
    private val gson: Gson,
) {
    private val preferences = context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    fun save(token: String, user: UserDto) {
        preferences.edit()
            .putString(KEY_TOKEN, token)
            .putString(KEY_USER, gson.toJson(user))
            .apply()
    }

    fun token(): String? = preferences.getString(KEY_TOKEN, null)

    fun user(): UserDto? = preferences.getString(KEY_USER, null)?.let { json ->
        runCatching { gson.fromJson(json, UserDto::class.java) }.getOrNull()
    }

    fun clear() {
        preferences.edit().clear().apply()
    }

    private companion object {
        const val PREFERENCES_NAME = "auth_session"
        const val KEY_TOKEN = "token"
        const val KEY_USER = "user"
    }
}
