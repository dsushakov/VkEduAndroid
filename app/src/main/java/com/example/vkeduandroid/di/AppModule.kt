package com.example.vkeduandroid.di

import android.app.Application
import androidx.room.Room
import com.example.vkeduandroid.data.AppApi
import com.example.vkeduandroid.data.appcatalog.AppCatalogMapper
import com.example.vkeduandroid.data.appcatalog.AppCatalogRepoImpl
import com.example.vkeduandroid.data.appdetails.AppDetailsMapper
import com.example.vkeduandroid.data.appdetails.AppDetailsRepositoryImpl
import com.example.vkeduandroid.data.appdetails.local.AppDatabase
import com.example.vkeduandroid.data.appdetails.local.AppDetailsDao
import com.example.vkeduandroid.data.appdetails.local.AppDetailsEntityMapper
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
    fun provideAppDetailsRepository(
        api: AppApi,
        dao: AppDetailsDao,
        mapper: AppDetailsMapper,
        entityMapper: AppDetailsEntityMapper
    ): AppDetailsRepository {
        return AppDetailsRepositoryImpl(api, dao, mapper, entityMapper)
    }

    @Provides
    @Singleton
    fun provideGetAppDetailsUseCase(repository: AppDetailsRepository): GetAppDetailsUseCase {
        return GetAppDetailsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideDatabase(app: Application): AppDatabase {
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideAppDetailsDao(database: AppDatabase): AppDetailsDao {
        return database.appDetailsDao()
    }

    @Provides
    @Singleton
    fun provideAppDetailsEntityMapper(): AppDetailsEntityMapper {
        return AppDetailsEntityMapper()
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