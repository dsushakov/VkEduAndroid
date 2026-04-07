package com.example.vkeduandroid.data

import com.example.vkeduandroid.data.appcatalog.AppCatalogDto
import com.example.vkeduandroid.data.appdetails.AppDetailsDto
import retrofit2.http.GET
import retrofit2.http.Path

interface AppApi {
    @GET("catalog")
    suspend fun getAppCatalog(): List<AppCatalogDto>

    @GET("catalog/{id}")
    suspend fun getAppDetails(@Path("id") id: String): AppDetailsDto
}