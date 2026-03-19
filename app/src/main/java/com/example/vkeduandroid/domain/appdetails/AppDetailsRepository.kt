package com.example.vkeduandroid.domain.appdetails

interface AppDetailsRepository {
    suspend fun get(): AppDetails
}