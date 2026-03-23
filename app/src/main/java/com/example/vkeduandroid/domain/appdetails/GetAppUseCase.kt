package com.example.vkeduandroid.domain.appdetails

import com.example.vkeduandroid.domain.Category

class GetAppDetailsUseCase(
    private val appDetailsRepository: AppDetailsRepository,
) {
    suspend operator fun invoke(id: String): AppDetails {
        val app: AppDetails = appDetailsRepository.get(id)

        if (app.category == Category.GAME) {
            throw IllegalStateException()
        }

        return app
    }
}