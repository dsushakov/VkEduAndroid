package com.example.vkeduandroid.appdetails

import com.example.vkeduandroid.domain.Category
import com.example.vkeduandroid.domain.appdetails.AppDetails
import com.example.vkeduandroid.domain.appdetails.AppDetailsRepository
import com.example.vkeduandroid.domain.appdetails.GetAppDetailsUseCase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class GetAppDetailsUseCaseTest {

    private lateinit var useCase: GetAppDetailsUseCase
    private lateinit var repository: AppDetailsRepository

    private val testAppId = "test-app-id"
    private val testAppDetails = AppDetails(
        id = testAppId,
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

    @Before
    fun setup() {
        repository = mock()
        useCase = GetAppDetailsUseCase(repository)
    }

    @Test
    fun `getAppDetails with valid id EXPECT delegated result matching repository data`() = runTest {
        whenever(repository.getAppDetails(testAppId)).thenReturn(flowOf(testAppDetails))

        val result = useCase.getAppDetails(testAppId).first()

        assertEquals(testAppId, result.id)
        assertEquals("Test App", result.name)
        assertEquals("Test Developer", result.developer)
        assertEquals(Category.EDUCATION, result.category)
        assertEquals(12, result.ageRating)
        assertEquals(100.5f, result.size)
        assertEquals("https://example.com/icon.png", result.iconUrl)
        assertEquals(listOf("https://example.com/screen1.png"), result.screenshotUrlList)
        assertEquals("Test description", result.description)
        assertEquals(false, result.isInWishlist)

        verify(repository).getAppDetails(testAppId)
    }

    @Test
    fun `getAppDetails with different app ids EXPECT correct id in result for each call`() = runTest {
        val appIds = listOf("app-1", "app-2", "app-3")
        appIds.forEach { appId ->
            val expectedApp = testAppDetails.copy(id = appId)
            whenever(repository.getAppDetails(appId)).thenReturn(flowOf(expectedApp))
            
            val result = useCase.getAppDetails(appId).first()

            assertEquals(appId, result.id)
        }
    }
}