package com.example.vkeduandroid.domain.appcatalog

interface AppCatalogRepository {
    suspend fun get(): List<CatalogApp>
}