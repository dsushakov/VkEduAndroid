package com.example.vkeduandroid.presentation.appscatalog

import androidx.compose.runtime.Immutable
import com.example.vkeduandroid.domain.appcatalog.CatalogApp

@Immutable
sealed interface AppCatalogState {
    data object Error : AppCatalogState
    data object Loading : AppCatalogState
    data class Content(
        val apps: List<CatalogApp>
    ) : AppCatalogState
}