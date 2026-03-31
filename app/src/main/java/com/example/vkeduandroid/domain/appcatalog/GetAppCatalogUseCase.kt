package com.example.vkeduandroid.domain.appcatalog

// Юзкейс для демонстрации понимания компонентов слоистой архитектуры
class GetCatalogAppUseCase(
    private val appCatalogRepository: AppCatalogRepository,
) {
    suspend operator fun invoke(): List<CatalogApp> {
        val apps: List<CatalogApp> = appCatalogRepository.get()

        // Любая логика для иммитации логики юзкейса
        // Для примера. Если доп. логика не нужна, можем напрямую обращаться к repo из VM

        return apps
    }
}