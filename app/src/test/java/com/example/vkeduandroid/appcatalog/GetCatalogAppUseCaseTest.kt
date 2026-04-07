package com.example.vkeduandroid.appcatalog

import com.example.vkeduandroid.domain.Category
import com.example.vkeduandroid.domain.appcatalog.AppCatalogRepository
import com.example.vkeduandroid.domain.appcatalog.CatalogApp
import com.example.vkeduandroid.domain.appcatalog.GetCatalogAppUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class GetCatalogAppUseCaseTest {

    private lateinit var useCase: GetCatalogAppUseCase
    private lateinit var repository: AppCatalogRepository

    private val testAppList = listOf(
        CatalogApp(
            id = "app-1",
            name = "App One",
            category = Category.EDUCATION,
            iconUrl = "https://example.com/icon1.png",
            description = "First app description"
        ),
        CatalogApp(
            id = "app-2",
            name = "App Two",
            category = Category.GAME,
            iconUrl = "https://example.com/icon2.png",
            description = "Second app description"
        ),
        CatalogApp(
            id = "app-3",
            name = "App Three",
            category = Category.PRODUCTIVITY,
            iconUrl = "https://example.com/icon3.png",
            description = "Third app description"
        )
    )

    @Before
    fun setup() {
        repository = mock()
        useCase = GetCatalogAppUseCase(repository)
    }

    @Test
    fun `invoke when repository returns empty list EXPECT empty result list`() = runTest {
        whenever(repository.get()).thenReturn(emptyList())

        val result = useCase()

        assertEquals(0, result.size)
        verify(repository).get()
    }

    @Test
    fun `invoke when repository returns apps EXPECT result matching repository data`() = runTest {
        whenever(repository.get()).thenReturn(testAppList)

        val result = useCase()

        verify(repository).get()

        result.forEachIndexed { index, catalogApp ->
            assertEquals(testAppList[index].id, catalogApp.id)
            assertEquals(testAppList[index].name, catalogApp.name)
            assertEquals(testAppList[index].category, catalogApp.category)
            assertEquals(testAppList[index].iconUrl, catalogApp.iconUrl)
            assertEquals(testAppList[index].description, catalogApp.description)
        }
    }

    @Test
    fun `invoke called multiple times EXPECT correct results and verified repository calls`() = runTest {
        whenever(repository.get()).thenReturn(testAppList)

        val result1 = useCase()
        val result2 = useCase()
        val result3 = useCase()

         assertEquals(3, result1.size)
        assertEquals(3, result2.size)
        assertEquals(3, result3.size)

        assertEquals(testAppList, result1)
        assertEquals(testAppList, result2)
        assertEquals(testAppList, result3)

        verify(repository, org.mockito.kotlin.times(3)).get()
    }
}