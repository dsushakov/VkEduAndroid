package com.example.vkeduandroid.data.appcatalog

import com.example.vkeduandroid.domain.appcatalog.CatalogApp

class AppCatalogMapper {
    fun toDomain(dto: AppCatalogDto): CatalogApp = CatalogApp(
        id = dto.id,
        name = dto.name,
        category = dto.category,
        iconUrl = dto.icon,
        description = dto.description,
    )
}