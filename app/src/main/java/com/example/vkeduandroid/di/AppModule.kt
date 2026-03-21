package com.example.vkeduandroid.di

import com.example.vkeduandroid.data.appcatalog.AppCatalogApi
import com.example.vkeduandroid.data.appcatalog.AppCatalogMapper
import com.example.vkeduandroid.data.appcatalog.AppCatalogRepoImpl
import com.example.vkeduandroid.data.appdetails.AppApi
import com.example.vkeduandroid.data.appdetails.AppDetailsMapper
import com.example.vkeduandroid.data.appdetails.AppDetailsRepositoryImpl
import com.example.vkeduandroid.domain.appcatalog.AppCatalogRepository
import com.example.vkeduandroid.domain.appcatalog.GetCatalogAppUseCase
import com.example.vkeduandroid.domain.appdetails.AppDetailsRepository
import com.example.vkeduandroid.domain.appdetails.GetAppDetailsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideAppApi(): AppApi {
        return AppApi()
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
    fun provideAppCatalogApi(): AppCatalogApi {
        return AppCatalogApi()
    }

    @Provides
    @Singleton
    fun provideAppCatalogMapper(): AppCatalogMapper {
        return AppCatalogMapper()
    }

    @Provides
    @Singleton
    fun provideAppCatalogRepository(appCatalogApi: AppCatalogApi, mapper: AppCatalogMapper): AppCatalogRepository {
        return AppCatalogRepoImpl(appCatalogApi, mapper)
    }

    @Provides
    @Singleton
    fun provideGetCatalogAppUseCase(repository: AppCatalogRepository): GetCatalogAppUseCase {
        return GetCatalogAppUseCase(repository)
    }
}