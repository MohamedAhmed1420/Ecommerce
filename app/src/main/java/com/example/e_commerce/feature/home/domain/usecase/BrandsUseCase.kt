package com.example.e_commerce.feature.home.domain.usecase

import com.example.e_commerce.feature.home.domain.repo.CommerceRepo

class BrandsUseCase(val commerceRepo: CommerceRepo) {
    suspend fun call()=commerceRepo.FetchBrands()
}