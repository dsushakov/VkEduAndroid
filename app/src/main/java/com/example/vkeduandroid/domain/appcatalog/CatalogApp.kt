package com.example.vkeduandroid.domain.appcatalog

import com.example.vkeduandroid.domain.Category

data class CatalogApp(
    val id: String,
    val name: String,
    val category: Category,
    val iconUrl: String,
    val description: String,
)