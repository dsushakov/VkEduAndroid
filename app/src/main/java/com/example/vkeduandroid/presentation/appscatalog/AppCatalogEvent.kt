package com.example.vkeduandroid.presentation.appscatalog

sealed interface AppCatalogEvent {
    data object UnderDevelopment : AppCatalogEvent
    data class NavigateToAppDetails(val id: String) : AppCatalogEvent

}