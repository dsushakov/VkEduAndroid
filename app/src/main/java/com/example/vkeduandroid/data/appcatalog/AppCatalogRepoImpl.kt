package com.example.vkeduandroid.data.appcatalog

import com.example.vkeduandroid.domain.appcatalog.AppCatalogRepository
import com.example.vkeduandroid.domain.appcatalog.CatalogApp

class AppCatalogRepoImpl : AppCatalogRepository {
    private val appApi = AppCatalogApi()
    private val mapper = AppCatalogMapper()

    override suspend fun get(): List<CatalogApp> {
        val dto = appApi.get()
        val domain = dto.map { mapper.toDomain(it) }
        return domain
    }
}