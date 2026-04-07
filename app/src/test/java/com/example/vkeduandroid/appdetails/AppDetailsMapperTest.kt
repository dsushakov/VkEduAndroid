package com.example.vkeduandroid.appdetails

import com.example.vkeduandroid.data.appdetails.AppDetailsDto
import com.example.vkeduandroid.data.appdetails.AppDetailsMapper
import com.example.vkeduandroid.domain.Category
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class AppDetailsMapperTest {

    private lateinit var mapper: AppDetailsMapper

    @Before
    fun setup() {
        mapper = AppDetailsMapper()
    }

    @Test
    fun `toDomain with valid dto EXPECT correctly mapped basic fields`() {
        val dto = AppDetailsDto(
            id = "test-id",
            name = "Test App",
            developer = "Test Developer",
            category = Category.EDUCATION,
            ageRating = 12,
            size = 100.5,
            icon = "https://example.com/icon.png",
            screenshots = null,
            description = "Test description"
        )

        val result = mapper.toDomain(dto)

        assertEquals("test-id", result.id)
        assertEquals("Test App", result.name)
        assertEquals("Test Developer", result.developer)
        assertEquals(Category.EDUCATION, result.category)
        assertEquals(12, result.ageRating)
        assertEquals("Test description", result.description)
    }

    @Test
    fun `toDomain with double size EXPECT size converted to float`() {
        val dto = AppDetailsDto(
            id = "test-id",
            name = "Test App",
            developer = "Test Developer",
            category = Category.GAME,
            ageRating = 18,
            size = 256.789,
            icon = "https://example.com/icon.png",
            screenshots = null,
            description = "Test description"
        )

        val result = mapper.toDomain(dto)

        assertEquals(256.789f, result.size, 0.001f)
    }

    @Test
    fun `toDomain with icon url EXPECT iconUrl matches dto icon`() {
        val iconUrl = "https://example.com/my-icon.png"
        val dto = AppDetailsDto(
            id = "test-id",
            name = "Test App",
            developer = "Test Developer",
            category = Category.PRODUCTIVITY,
            ageRating = 3,
            size = 50.0,
            icon = iconUrl,
            screenshots = null,
            description = "Test description"
        )

        val result = mapper.toDomain(dto)

        assertEquals(iconUrl, result.iconUrl)
    }

    @Test
    fun `toDomain with screenshots list EXPECT screenshotUrlList matches dto screenshots`() {
        val screenshots = listOf(
            "https://example.com/screen1.png",
            "https://example.com/screen2.png",
            "https://example.com/screen3.png"
        )
        val dto = AppDetailsDto(
            id = "test-id",
            name = "Test App",
            developer = "Test Developer",
            category = Category.SOCIAL,
            ageRating = 16,
            size = 75.5,
            icon = "https://example.com/icon.png",
            screenshots = screenshots,
            description = "Test description"
        )

        val result = mapper.toDomain(dto)

        assertEquals(screenshots, result.screenshotUrlList)
        assertEquals(3, result.screenshotUrlList?.size)
    }

    @Test
    fun `toDomain with null screenshots EXPECT screenshotUrlList is null`() {
        val dto = AppDetailsDto(
            id = "test-id",
            name = "Test App",
            developer = "Test Developer",
            category = Category.MUSIC,
            ageRating = 0,
            size = 10.0,
            icon = "https://example.com/icon.png",
            screenshots = null,
            description = "Test description"
        )

        val result = mapper.toDomain(dto)

        assertEquals(null, result.screenshotUrlList)
    }
}