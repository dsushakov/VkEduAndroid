package com.example.vkeduandroid.di

import com.example.vkeduandroid.data.AppApi
import com.example.vkeduandroid.data.appcatalog.AppCatalogMapper
import com.example.vkeduandroid.data.appcatalog.AppCatalogRepoImpl
import com.example.vkeduandroid.data.appdetails.AppDetailsMapper
import com.example.vkeduandroid.data.appdetails.AppDetailsRepositoryImpl
import com.example.vkeduandroid.domain.appcatalog.AppCatalogRepository
import com.example.vkeduandroid.domain.appcatalog.GetCatalogAppUseCase
import com.example.vkeduandroid.domain.appdetails.AppDetailsRepository
import com.example.vkeduandroid.domain.appdetails.GetAppDetailsUseCase
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("http://185.103.109.134")
            .addConverterFactory(Json{
                ignoreUnknownKeys = true
            }.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    @Provides
    @Singleton
    fun provideAppApi(retrofit: Retrofit): AppApi {
        return retrofit.create(AppApi::class.java)
    }

    @Provides
    @Singleton
    fun provideAppDetailsMapper(): AppDetailsMapper {
        return AppDetailsMapper()
    }

    @Provides
    @Singleton
    fun provideAppDetailsRepository(appApi: AppApi, mapper: AppDetailsMapper): AppDetailsRepository {
        return AppDetailsRepositoryImpl(appApi, mapper)
    }

    @Provides
    @Singleton
    fun provideGetAppDetailsUseCase(repository: AppDetailsRepository): GetAppDetailsUseCase {
        return GetAppDetailsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideAppCatalogMapper(): AppCatalogMapper {
        return AppCatalogMapper()
    }

    @Provides
    @Singleton
    fun provideAppCatalogRepository(appApi: AppApi, mapper: AppCatalogMapper): AppCatalogRepository {
        return AppCatalogRepoImpl(appApi, mapper)
    }

    @Provides
    @Singleton
    fun provideGetCatalogAppUseCase(repository: AppCatalogRepository): GetCatalogAppUseCase {
        return GetCatalogAppUseCase(repository)
    }
}