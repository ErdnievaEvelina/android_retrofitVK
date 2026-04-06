package com.example.android_retrofit.usecase

import com.example.android_retrofit.data.AppDetailRepository
import com.example.android_retrofit.data.model.AppDetail
import com.example.android_retrofit.domain.usecase.GetAppDetailsUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test
import java.io.IOException
import kotlin.test.assertFailsWith

class GetAppDetailsUseCaseTest {
    private lateinit var useCase: GetAppDetailsUseCase
    private lateinit var mockRepository: AppDetailRepository

    @Before
    fun setUp() {
        mockRepository = mockk()
        useCase = GetAppDetailsUseCase(mockRepository)
    }
    @Test
    fun `invoke should return app details when repository returns data`() = runTest {
        val testId = "123"
        val expectedApp = AppDetail(
            id = testId,
            name = "New Aphene",
            developer = "Egorov Alexei",
            category = "Test",
            ageRating = 23,
            size = 4.6,
            iconUrl = "https://test.com/icon.png",
            screenshotUrlList = null,
            description = "bank-app",
            isInWishlist = false
        )

        coEvery { mockRepository.getAppDetails(testId) } returns expectedApp

        val result = useCase(testId)

        assertNotNull(result)
        assertEquals(expectedApp.id, result.id)
        assertEquals(expectedApp.name, result.name)

        coVerify(exactly = 1) { mockRepository.getAppDetails(testId) }
    }
    @Test
    fun `invoke should throw exception when repository fails`() = runTest {
        val testId = "167"

        coEvery { mockRepository.getAppDetails(testId) } throws IOException("Network error")

        assertFailsWith<IOException> {
            useCase(testId)
        }
    }
    @Test
    fun `invoke should throw exception when id is empty`() = runTest {
        val emptyId = ""

        assertFailsWith<IllegalArgumentException> {
            useCase(emptyId)
        }

        coVerify(exactly = 0) { mockRepository.getAppDetails(any()) }
    }
    @Test
    fun `toggleWishlist should call repository`() = runTest {
        val testId = "1"

        coEvery { mockRepository.toggleWishlist(testId) } returns Unit

        useCase.toggleWishlist(testId)
        coVerify(exactly = 1) { mockRepository.toggleWishlist(testId) }
    }
}