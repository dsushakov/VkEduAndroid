package com.example.vkeduandroid.data.appcatalog

import com.example.vkeduandroid.domain.Category
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AppCatalogDto(
    val id: String,
    val name: String,
    val category: Category,
    @SerialName("iconUrl")
    val icon: String,
    val description: String,
)