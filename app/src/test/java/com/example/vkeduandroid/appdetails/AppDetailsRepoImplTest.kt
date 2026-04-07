package com.example.vkeduandroid.appdetails

import com.example.vkeduandroid.data.AppApi
import com.example.vkeduandroid.data.appdetails.AppDetailsDto
import com.example.vkeduandroid.data.appdetails.AppDetailsMapper
import com.example.vkeduandroid.data.appdetails.AppDetailsRepositoryImpl
import com.example.vkeduandroid.data.appdetails.local.AppDetailsDao
import com.example.vkeduandroid.data.appdetails.local.AppDetailsEntity
import com.example.vkeduandroid.data.appdetails.local.AppDetailsEntityMapper
import com.example.vkeduandroid.domain.Category
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class AppDetailsRepoImplTest {

    private lateinit var repository: AppDetailsRepositoryImpl
    private lateinit var appApi: AppApi
    private lateinit var dao: AppDetailsDao
    private lateinit var mapper: AppDetailsMapper
    private lateinit var entityMapper: AppDetailsEntityMapper

    private val testAppId = "test-app-id"

    private val testDto = AppDetailsDto(
        id = testAppId,
        name = "Test App",
        developer = "Test Developer",
        category = Category.EDUCATION,
        ageRating = 12,
        size = 100.5,
        icon = "https://example.com/icon.png",
        screenshots = listOf("https://example.com/screen1.png", "https://example.com/screen2.png"),
        description = "Test description"
    )

    private val testEntity = AppDetailsEntity(
        id = testAppId,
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

    @Before
    fun setup() {
        appApi = mock()
        dao = mock()
        mapper = AppDetailsMapper()
        entityMapper = AppDetailsEntityMapper()
        repository = AppDetailsRepositoryImpl(appApi, dao, mapper, entityMapper)
    }

    @Test
    fun `getAppDetails when entity exists in cache EXPECT cached domain model and no API call`() = runTest {
        whenever(dao.getAppDetails(testAppId)).thenReturn(flowOf(testEntity))

        val result = repository.getAppDetails(testAppId).first()

        assertEquals(testAppId, result.id)
        assertEquals("Test App", result.name)
        assertEquals(Category.EDUCATION, result.category)
        assertFalse(result.isInWishlist)

        verify(appApi, never()).getAppDetails(any())
    }

    @Test
    fun `getAppDetails when entity not in cache EXPECT fetched from API and saved to DB`() = runTest {
        whenever(dao.getAppDetails(testAppId)).thenReturn(flowOf(null))
        whenever(appApi.getAppDetails(testAppId)).thenReturn(testDto)

        
        val result = repository.getAppDetails(testAppId).first()

        assertEquals(testAppId, result.id)
        assertEquals("Test App", result.name)
        assertEquals("Test Developer", result.developer)
        assertEquals(12, result.ageRating)
        assertEquals(100.5f, result.size, 0.001f)
    }

    @Test
    fun `toggleWishlist when app not in wishlist EXPECT update status to true`() = runTest {
        val entityNotInWishlist = testEntity.copy(isInWishlist = false)
        whenever(dao.getAppDetails(testAppId)).thenReturn(flowOf(entityNotInWishlist))

        repository.toggleWishlist(testAppId)

        verify(dao).updateWishlistStatus(testAppId, true)
    }

    @Test
    fun `toggleWishlist when app in wishlist EXPECT update status to false`() = runTest {
        val entityInWishlist = testEntity.copy(isInWishlist = true)
        whenever(dao.getAppDetails(testAppId)).thenReturn(flowOf(entityInWishlist))

        repository.toggleWishlist(testAppId)

        verify(dao).updateWishlistStatus(testAppId, false)
    }

    @Test
    fun `toggleWishlist when entity does not exist EXPECT no DAO update call`() = runTest {
        whenever(dao.getAppDetails(testAppId)).thenReturn(flowOf(null))

        repository.toggleWishlist(testAppId)

        verify(dao, never()).updateWishlistStatus(any(), any())
    }
}