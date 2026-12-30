package com.example.e_commerce.feature.home.domain.usecase

import com.example.e_commerce.feature.home.data.api.CommerceService
import com.example.e_commerce.feature.home.domain.repo.CommerceRepo

class CategoriesUseCase(val commerceRepo: CommerceRepo) {
    suspend fun call()=commerceRepo.FetchCategories()
}