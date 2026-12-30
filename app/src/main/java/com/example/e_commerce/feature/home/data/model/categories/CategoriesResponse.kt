package com.example.e_commerce.feature.home.data.model.categories

import com.google.gson.annotations.SerializedName

data class CategoriesResponse(

	@field:SerializedName("metadata")
	val metadata: Metadata? = null,

	@field:SerializedName("data")
	val data: List<CategoryModels?>? = null,

	@field:SerializedName("results")
	val results: Int? = null
)