package com.example.vkeduandroid.presentation.appscatalog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.vkeduandroid.domain.Category
import com.example.vkeduandroid.domain.appcatalog.CatalogApp
import com.example.vkeduandroid.presentation.theme.VkEducationTheme

@Composable
fun AppCatalogContent(
    content: AppCatalogState.Content,
    onLogoClick: () -> Unit,
    onAppCardClick: (id: String) -> Unit
) {
    val apps = content.apps

    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.primary)
            .safeDrawingPadding()
    ) {
        AppCatalogHeader(onLogoClick)
        AppCatalogList(apps, onAppCardClick)
    }
}

@Preview
@Composable
private fun Preview() {
    VkEducationTheme {
        AppCatalogContent(
            content = AppCatalogState.Content(
                apps = List(10) {
                    CatalogApp(
                        id = "",
                        name = "Гильдия Героев: Экшен ММО РПГ",
                        category = Category.GAME,
                        iconUrl = "https://static.rustore.ru/imgproxy/APsbtHxkVa4MZ0DXjnIkSwFQ_KVIcqHK9o3gHY6pvOQ/preset:web_app_icon_62/plain/https://static.rustore.ru/apk/393868735/content/ICON/3f605e3e-f5b3-434c-af4d-77bc5f38820e.png@webp",
                        description = "Легендарный рейд героев в Фэнтези РПГ. Станьте героем гильдии и зразите мастера подземелья!"
                    )
                }
            ),
            onLogoClick = {},
            onAppCardClick = {},
        )
    }
}