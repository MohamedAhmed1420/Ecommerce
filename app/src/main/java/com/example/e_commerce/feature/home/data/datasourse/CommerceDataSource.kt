package com.example.e_commerce.feature.home.data.datasourse

import com.example.e_commerce.feature.home.data.model.brands.BrandsResponse
import com.example.e_commerce.feature.home.data.model.categories.CategoriesResponse
import com.example.e_commerce.feature.home.data.model.wishlist.WishListResponse

interface CommerceDataSource {
    suspend fun FetchCategories(): CategoriesResponse
    suspend fun FetchBrands(): BrandsResponse

}