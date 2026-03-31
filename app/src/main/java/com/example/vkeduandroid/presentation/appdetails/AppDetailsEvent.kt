package com.example.vkeduandroid.presentation.appdetails

sealed interface AppDetailsEvent {
    data object UnderDevelopment : AppDetailsEvent
    data object NavigateBack : AppDetailsEvent

}