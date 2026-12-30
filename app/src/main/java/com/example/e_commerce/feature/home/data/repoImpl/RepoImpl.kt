package com.example.e_commerce.feature.home.data.repoImpl

import com.example.e_commerce.feature.home.data.datasourse.CommerceDataSource
import com.example.e_commerce.feature.home.domain.entity.BrandEntity
import com.example.e_commerce.feature.home.domain.entity.CategoryEntity
import com.example.e_commerce.feature.home.domain.repo.CommerceRepo

class RepoImpl(val apiDataSource: CommerceDataSource) : CommerceRepo {
    override suspend fun FetchCategories(): List<CategoryEntity> {
        val response = apiDataSource.FetchCategories()
        val categoriesModelsList = response.data ?: emptyList()
        val categoriesEntityList = categoriesModelsList.filterNotNull().map { it.toEntity() }
        return categoriesEntityList
    }

    override suspend fun FetchBrands(): List<BrandEntity> {
        val response = apiDataSource.FetchBrands()
        val brandsModelsList = response.data ?: emptyList()
        val brandsEntityList = brandsModelsList.filterNotNull().map { it.toEntity() }
        return brandsEntityList
    }


}
