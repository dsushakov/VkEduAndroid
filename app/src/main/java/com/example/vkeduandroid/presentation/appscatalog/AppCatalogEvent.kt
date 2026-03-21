package com.example.vkeduandroid.presentation.appscatalog

sealed interface AppCatalogEvent {
    data object UnderDevelopment : AppCatalogEvent
    data object NavigateToAppDetails : AppCatalogEvent

}