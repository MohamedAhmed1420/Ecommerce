package com.example.e_commerce.feature.home.data.model.brands

import com.example.e_commerce.feature.home.domain.entity.BrandEntity
import com.google.gson.annotations.SerializedName

data class BrandModels(

	@field:SerializedName("image")
	val image: String? = null,

	@field:SerializedName("createdAt")
	val createdAt: String? = null,

	@field:SerializedName("name")
	val name: String? = null,

	@field:SerializedName("_id")
	val id: String? = null,

	@field:SerializedName("slug")
	val slug: String? = null,

	@field:SerializedName("updatedAt")
	val updatedAt: String? = null
){
	fun toEntity()= BrandEntity(
        id = id,
        name = name,
        image = image
    )
}