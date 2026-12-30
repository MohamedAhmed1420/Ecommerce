package com.example.e_commerce.feature.auth.data.dto

import com.example.e_commerce.feature.auth.domain.entities.User
import com.google.gson.annotations.SerializedName

data class UserDto(
    @SerializedName("_id")
    val id: String? = null,
    val name: String? = null,
    @SerializedName("phone")
    val phoneNumber: String? = null,
    val email: String? = null,
) {
    fun toDomain(): User = User(
        id = id.orEmpty(),
        name = name.orEmpty(),
        phoneNumber = phoneNumber.orEmpty(),
        email = email.orEmpty(),
    )
}
