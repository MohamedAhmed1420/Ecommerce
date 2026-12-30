package com.example.e_commerce.feature.home.data.model.brands

import com.google.gson.annotations.SerializedName

data class BrandsResponse(

    @field:SerializedName("metadata")
	val metadata: Metadata? = null,

    @field:SerializedName("data")
	val data: List<BrandModels?>? = null,

    @field:SerializedName("results")
	val results: Int? = null
)