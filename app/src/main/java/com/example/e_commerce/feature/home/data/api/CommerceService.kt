package com.example.e_commerce.feature.home.data.api

import com.example.e_commerce.feature.home.data.model.brands.BrandsResponse
import com.example.e_commerce.feature.home.data.model.categories.CategoriesResponse
import com.example.e_commerce.feature.home.data.model.wishlist.WishListResponse
import retrofit2.http.GET
import retrofit2.http.POST

interface CommerceService {
    @GET("api/v1/categories")
    suspend fun getCategories(): CategoriesResponse

    @GET("api/v1/brands")
    suspend fun getBrands(): BrandsResponse


}