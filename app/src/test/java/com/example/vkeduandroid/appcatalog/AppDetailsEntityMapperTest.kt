package com.example.vkeduandroid.appcatalog

import com.example.vkeduandroid.data.appdetails.local.AppDetailsEntity
import com.example.vkeduandroid.data.appdetails.local.AppDetailsEntityMapper
import com.example.vkeduandroid.domain.Category
import com.example.vkeduandroid.domain.appdetails.AppDetails
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class AppDetailsEntityMapperTest {

    private lateinit var mapper: AppDetailsEntityMapper

    @Before
    fun setup() {
        mapper = AppDetailsEntityMapper()
    }

    private val testDomain = AppDetails(
        id = "test-id",
        name = "Test App",
        developer = "Test Developer",
        category = Category.EDUCATION,
        ageRating = 12,
        size = 100.5f,
        iconUrl = "https://example.com/icon.png",
        screenshotUrlList = listOf("https://example.com/screen1.png"),
        description = "Test description",
        isInWishlist = false
    )

    private val testEntity = AppDetailsEntity(
        id = "test-id",
        name = "Test App",
        developer = "Test Developer",
        category = Category.EDUCATION,
        ageRating = 12,
        size = 100.5f,
        iconUrl = "https://example.com/icon.png",
        screenshots = null,
        description = "Test description",
        isInWishlist = false
    )

    @Test
    fun `toEntity with valid domain EXPECT correctly mapped basic fields`() {
        val result = mapper.toEntity(testDomain)

        assertEquals(testDomain.id, result.id)
        assertEquals(testDomain.name, result.name)
        assertEquals(testDomain.developer, result.developer)
        assertEquals(testDomain.category, result.category)
        assertEquals(testDomain.ageRating, result.ageRating)
        assertEquals(testDomain.description, result.description)
    }

    @Test
    fun `toDomain with valid entity EXPECT correctly mapped basic fields`() {

        val result = mapper.toDomain(testEntity)

        assertEquals(testEntity.id, result.id)
        assertEquals(testEntity.name, result.name)
        assertEquals(testEntity.developer, result.developer)
        assertEquals(testEntity.category, result.category)
        assertEquals(testEntity.ageRating, result.ageRating)
        assertEquals(testEntity.description, result.description)
    }
}