package com.example.vkeduandroid.domain.appdetails

import kotlinx.coroutines.flow.Flow

class GetAppDetailsUseCase(
    private val appDetailsRepository: AppDetailsRepository,
) {
    suspend fun getAppDetails(appId: String): Flow<AppDetails> =
        appDetailsRepository.getAppDetails(appId)
}