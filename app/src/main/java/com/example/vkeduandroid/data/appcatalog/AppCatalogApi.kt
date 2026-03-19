package com.example.vkeduandroid.data.appcatalog

import com.example.vkeduandroid.domain.Category
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

// Представим, что этот класс ходит в сеть.
class AppCatalogApi {
    suspend fun get(): List<AppCatalogDto> {
        // Эмулируем загрузку с бэкенда
        delay(2.seconds)


        val app = AppCatalogDto(
            name = "Гильдия Героев: Экшен ММО РПГ",
            category = Category.GAME,
            icon = "https://static.rustore.ru/imgproxy/APsbtHxkVa4MZ0DXjnIkSwFQ_KVIcqHK9o3gHY6pvOQ/preset:web_app_icon_62/plain/https://static.rustore.ru/apk/393868735/content/ICON/3f605e3e-f5b3-434c-af4d-77bc5f38820e.png@webp",
            description = "Легендарный рейд героев в Фэнтези РПГ. Станьте героем гильдии и зразите мастера подземелья!"
        )

        val apps = List(10) { app }

        return apps
    }
}