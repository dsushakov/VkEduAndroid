package com.example.vkeduandroid.data.appdetails

import com.example.vkeduandroid.domain.appdetails.AppDetails
import com.example.vkeduandroid.domain.appdetails.AppDetailsRepository

class AppDetailsRepositorImpl : AppDetailsRepository {
    private val appApi = AppApi()
    private val mapper = AppDetailsMapper()

    override suspend fun get(): AppDetails {
        val dto = appApi.get()
        val domain = mapper.toDomain(dto)
        return domain
    }
}