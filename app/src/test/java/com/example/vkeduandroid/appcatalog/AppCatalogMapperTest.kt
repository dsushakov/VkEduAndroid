package com.example.vkeduandroid.appcatalog

import com.example.vkeduandroid.data.appcatalog.AppCatalogDto
import com.example.vkeduandroid.data.appcatalog.AppCatalogMapper
import com.example.vkeduandroid.domain.Category
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class AppCatalogMapperTest {

    private lateinit var mapper: AppCatalogMapper

    @Before
    fun setup() {
        mapper = AppCatalogMapper()
    }

    @Test
    fun `toDomain with valid dto EXPECT correctly mapped basic fields`() {
        val dto = AppCatalogDto(
            id = "test-id",
            name = "Test App",
            category = Category.EDUCATION,
            icon = "https://example.com/icon.png",
            description = "Test description"
        )

        val result = mapper.toDomain(dto)

        assertEquals("test-id", result.id)
        assertEquals("Test App", result.name)
        assertEquals(Category.EDUCATION, result.category)
        assertEquals("https://example.com/icon.png", result.iconUrl)
        assertEquals("Test description", result.description)
    }

    @Test
    fun `toDomain with icon url EXPECT iconUrl matches dto icon`() {
        val iconUrl = "https://example.com/my-app-icon.png"
        val dto = AppCatalogDto(
            id = "app-123",
            name = "My App",
            category = Category.GAME,
            icon = iconUrl,
            description = "A great game"
        )

        val result = mapper.toDomain(dto)

        assertEquals(iconUrl, result.iconUrl)
    }

    @Test
    fun `toDomain with various categories EXPECT category matches dto category`() {
        val categories = listOf(
            Category.GAME,
            Category.PRODUCTIVITY,
            Category.SOCIAL,
            Category.MUSIC,
            Category.HEALTH
        )

        categories.forEach { category ->
            val dto = AppCatalogDto(
                id = "app-123",
                name = "My App",
                category = category,
                icon = "https://example.com/icon.png",
                description = "A great game"
            )

            val result = mapper.toDomain(dto)

            assertEquals(category, result.category)
        }
    }
}