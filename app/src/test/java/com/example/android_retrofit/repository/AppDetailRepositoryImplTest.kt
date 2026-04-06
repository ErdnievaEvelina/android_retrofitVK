package com.example.android_retrofit.repository

import com.example.android_retrofit.data.ApiService
import com.example.android_retrofit.data.AppDetailRepositoryImpl
import com.example.android_retrofit.data.local.AppDatabase
import com.example.android_retrofit.data.local.AppDetailsDao
import com.example.android_retrofit.data.local.AppDetailsEntity
import com.example.android_retrofit.data.local.AppDetailsMapper
import com.example.android_retrofit.data.model.AppDetail
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.unmockkAll
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test
import java.io.IOException
import kotlin.test.assertFailsWith

class AppDetailRepositoryImplTest {
    private lateinit var repository: AppDetailRepositoryImpl
    private lateinit var mockApiService: ApiService
    private lateinit var mockDatabase: AppDatabase
    private lateinit var mockDao: AppDetailsDao
    private lateinit var mapper: AppDetailsMapper
    @Before
    fun setUp() {
        mockApiService = mockk()
        mockDatabase = mockk()
        mockDao = mockk()
        mapper = AppDetailsMapper()

        every { mockDatabase.appDetailsDao() } returns mockDao

        repository = AppDetailRepositoryImpl(
            apiService = mockApiService,
            database = mockDatabase,
            mapper = mapper
        )
    }

    @After
    fun tearDown() {
        unmockkAll()
    }
    @Test
    fun `getAppDetails should return data from database when exists`() = runTest {
        val testId = "123"
        val expectedEntity = AppDetailsEntity(
            id = testId,
            name = "Test App",
            developer = "Smit John",
            category = "Test Category",
            ageRating = 23,
            size = 4.6,
            iconUrl = "https://test.com/icon.png",
            screenshots = "https://test.com/icon.png",
            description = "Test Description",
            isInWishlist = true
        )

        coEvery { mockDao.getAppDetails(testId) } returns expectedEntity

        val result = repository.getAppDetails(testId)

        assertNotNull(result)
        assertEquals(expectedEntity.id, result.id)
        assertEquals(expectedEntity.name, result.name)

        coVerify(exactly = 1) { mockDao.getAppDetails(testId) }
        coVerify(exactly = 0) { mockApiService.getAppDetails(any()) }
    }
    @Test
    fun `getAppDetails should fetch from network when not in database`() = runTest {
        val testId = "123"
        val expectedApiResponse = AppDetail(
            id = testId,
            name = "Test App",
            developer = "Smit John",
            category = "Test Category",
            ageRating = 23,
            size = 4.6,
            iconUrl = "https://test.com/icon.png",
            screenshotUrlList = null,
            description = "Test Description",
            isInWishlist = true
        )

        coEvery { mockDao.getAppDetails(testId) } returns null
        coEvery { mockApiService.getAppDetails(testId) } returns expectedApiResponse
        coEvery { mockDao.insertAppDetails(any()) } returns Unit

        val result = repository.getAppDetails(testId)

        assertNotNull(result)
        assertEquals(expectedApiResponse.id, result.id)
        assertEquals(expectedApiResponse.name, result.name)

        coVerify(exactly = 1) { mockApiService.getAppDetails(testId) }
        coVerify(exactly = 1) { mockDao.insertAppDetails(any()) }
    }
    @Test
    fun `getAppDetails should throw exception when network error occurs`() = runTest {
        val testId = "123"

        coEvery { mockDao.getAppDetails(testId) } returns null
        coEvery { mockApiService.getAppDetails(testId) } throws IOException("Network error")

        assertFailsWith<IOException> {
            repository.getAppDetails(testId)
        }

        coVerify(exactly = 0) { mockDao.insertAppDetails(any()) }
    }
    @Test
    fun `toggleWishlist should switch wishlist status`() = runTest {
        val testId = "123"
        val existingEntity = AppDetailsEntity(
            id = testId,
            name = "Test App",
            developer = "Smit John",
            category = "Test Category",
            ageRating = 23,
            size = 4.6,
            iconUrl = "https://test.com/icon.png",
            screenshots = "https://test.com/icon.png",
            description = "Test Description",
            isInWishlist = false
        )

        coEvery { mockDao.getAppDetails(testId) } returns existingEntity
        coEvery { mockDao.updateWishlistStatus(testId, true) } returns

        repository.toggleWishlist(testId)

        coVerify(exactly = 1) { mockDao.updateWishlistStatus(testId, true) }
    }
    @Test
    fun `toggleWishlist should not update when app not in database`() = runTest {
        val testId = "123"

        coEvery { mockDao.getAppDetails(testId) } returns null

        repository.toggleWishlist(testId)

        coVerify(exactly = 0) { mockDao.updateWishlistStatus(any(), any()) }
    }
}