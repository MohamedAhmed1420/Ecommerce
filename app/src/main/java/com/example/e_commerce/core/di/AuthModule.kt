package com.example.e_commerce.core.di

import com.example.e_commerce.feature.auth.data.api.AuthService
import com.example.e_commerce.feature.auth.data.datasources.AuthSessionStore
import com.example.e_commerce.feature.auth.data.datasources.AuthRemoteDataSource
import com.example.e_commerce.feature.auth.data.repositories.AuthRemoteDataSourceImpl
import com.example.e_commerce.feature.auth.data.repositories.AuthRepositoryImpl
import com.example.e_commerce.feature.auth.domain.repositories.AuthRepository
import com.google.gson.Gson
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AuthModule {
    @Binds
    @Singleton
    abstract fun bindAuthRepository(repository: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindAuthRemoteDataSource(
        dataSource: AuthRemoteDataSourceImpl,
    ): AuthRemoteDataSource

    companion object {
        @Provides
        @Singleton
        fun provideGson(): Gson = Gson()

        @Provides
        @Singleton
        fun provideOkHttpClient(sessionStore: AuthSessionStore): OkHttpClient {
            val logging = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BASIC
            }
            return OkHttpClient.Builder()
                .addInterceptor { chain ->
                    val request = chain.request().newBuilder().apply {
                        sessionStore.token()?.let { token -> header("token", token) }
                    }.build()
                    chain.proceed(request)
                }
                .addInterceptor(logging)
                .build()
        }

        @Provides
        @Singleton
        fun provideAuthService(client: OkHttpClient, gson: Gson): AuthService =
            Retrofit.Builder()
                .baseUrl("https://ecommerce.routemisr.com/")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build()
                .create(AuthService::class.java)
    }
}
