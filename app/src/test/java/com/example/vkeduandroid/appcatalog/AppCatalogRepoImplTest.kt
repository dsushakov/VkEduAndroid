package com.example.vkeduandroid.appcatalog

import com.example.vkeduandroid.data.AppApi
import com.example.vkeduandroid.data.appcatalog.AppCatalogDto
import com.example.vkeduandroid.data.appcatalog.AppCatalogMapper
import com.example.vkeduandroid.data.appcatalog.AppCatalogRepoImpl
import com.example.vkeduandroid.domain.Category
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlinx.coroutines.test.runTest

class AppCatalogRepoImplTest {

    private lateinit var repository: AppCatalogRepoImpl
    private lateinit var appApi: AppApi
    private lateinit var mapper: AppCatalogMapper

    private val testDtoList = listOf(
        AppCatalogDto(
            id = "app-1",
            name = "App One",
            category = Category.EDUCATION,
            icon = "https://example.com/icon1.png",
            description = "First app description"
        ),
        AppCatalogDto(
            id = "app-2",
            name = "App Two",
            category = Category.GAME,
            icon = "https://example.com/icon2.png",
            description = "Second app description"
        ),
        AppCatalogDto(
            id = "app-3",
            name = "App Three",
            category = Category.PRODUCTIVITY,
            icon = "https://example.com/icon3.png",
            description = "Third app description"
        )
    )

    @Before
    fun setup() {
        appApi = mock()
        mapper = AppCatalogMapper()
        repository = AppCatalogRepoImpl(appApi, mapper)
    }

    @Test
    fun `get when API returns empty list EXPECT empty result list`() = runTest {
        whenever(appApi.getAppCatalog()).thenReturn(emptyList())

        val result = repository.get()

        assertEquals(0, result.size)
        verify(appApi).getAppCatalog()
    }

    @Test
    fun `get when API returns DTOs EXPECT mapped domain list with correct fields`() = runTest {
        whenever(appApi.getAppCatalog()).thenReturn(testDtoList)

        val result = repository.get()

        verify(appApi).getAppCatalog()

        assertEquals(testDtoList.size, result.size)
        result.forEachIndexed { index, catalogApp ->
            assertEquals(testDtoList[index].id, catalogApp.id)
            assertEquals(testDtoList[index].name, catalogApp.name)
            assertEquals(testDtoList[index].category, catalogApp.category)
            assertEquals(testDtoList[index].icon, catalogApp.iconUrl)
            assertEquals(testDtoList[index].description, catalogApp.description)
        }
    }
}