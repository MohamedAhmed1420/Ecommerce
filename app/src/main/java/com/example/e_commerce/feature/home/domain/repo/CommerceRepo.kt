package com.example.e_commerce.feature.home.domain.repo

import com.example.e_commerce.feature.home.domain.entity.BrandEntity
import com.example.e_commerce.feature.home.domain.entity.CategoryEntity

interface CommerceRepo {
   suspend fun FetchCategories(): List<CategoryEntity>
   suspend fun FetchBrands(): List<BrandEntity>
}