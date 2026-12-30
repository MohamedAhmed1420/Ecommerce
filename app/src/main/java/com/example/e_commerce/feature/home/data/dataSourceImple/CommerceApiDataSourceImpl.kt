package com.example.e_commerce.feature.home.data.dataSourceImple

import com.example.e_commerce.feature.home.data.api.CommerceService
import com.example.e_commerce.feature.home.data.datasourse.CommerceDataSource
import com.example.e_commerce.feature.home.data.model.brands.BrandsResponse
import com.example.e_commerce.feature.home.data.model.categories.CategoriesResponse
import com.example.e_commerce.feature.home.data.model.wishlist.WishListResponse

class CommerceApiDataSourceImpl(val commerceService: CommerceService): CommerceDataSource {
    override suspend fun FetchCategories(): CategoriesResponse {
      return  commerceService.getCategories()
    }

    override suspend fun FetchBrands(): BrandsResponse {
        return  commerceService.getBrands()
    }



}