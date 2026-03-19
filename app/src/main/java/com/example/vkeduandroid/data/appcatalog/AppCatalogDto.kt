package com.example.vkeduandroid.data.appcatalog

import com.example.vkeduandroid.domain.Category

data class AppCatalogDto(
    val name: String,
    val category: Category,
    val icon: String,
    val description: String,
)