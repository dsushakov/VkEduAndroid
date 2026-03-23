package com.example.vkeduandroid.data.appdetails

import com.example.vkeduandroid.data.AppApi
import com.example.vkeduandroid.domain.appdetails.AppDetails
import com.example.vkeduandroid.domain.appdetails.AppDetailsRepository
import javax.inject.Inject

class AppDetailsRepositoryImpl @Inject constructor(
    private val appApi: AppApi,
    private val mapper: AppDetailsMapper
) : AppDetailsRepository {

    override suspend fun get(id: String): AppDetails {
        val dto = appApi.getAppDetails(id)
        val domain = mapper.toDomain(dto)
        return domain
    }
}