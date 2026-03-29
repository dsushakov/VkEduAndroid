package com.example.vkeduandroid.data.appcatalog

import com.example.vkeduandroid.data.AppApi
import com.example.vkeduandroid.domain.appcatalog.AppCatalogRepository
import com.example.vkeduandroid.domain.appcatalog.CatalogApp
import javax.inject.Inject

class AppCatalogRepoImpl @Inject constructor(
    private val appApi: AppApi,
    private val mapper: AppCatalogMapper
) : AppCatalogRepository {

    override suspend fun get(): List<CatalogApp> {
        val dto = appApi.getAppCatalog()
        val domain = dto.map { mapper.toDomain(it) }
        return domain
    }
}