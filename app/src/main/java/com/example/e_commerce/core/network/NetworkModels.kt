package com.example.e_commerce.core.network

import com.example.e_commerce.feature.home.data.api.CommerceService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

class NetworkModels {
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
        return client
    }

    fun provideRetrofit(client: OkHttpClient): Retrofit {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://ecommerce.routemisr.com")
            .addConverterFactory(GsonConverterFactory.create()).client(client).build()
        return retrofit
    }

    fun provideCommerceService(retrofit: Retrofit): CommerceService {
        val commerceService = retrofit.create<CommerceService>()
        return commerceService
    }
}