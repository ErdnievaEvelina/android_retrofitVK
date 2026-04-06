package com.example.android_retrofit.mapper

import com.example.android_retrofit.data.local.AppDetailsEntity
import com.example.android_retrofit.data.local.AppDetailsMapper
import com.example.android_retrofit.data.model.AppDetail
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class AppDetailsMapperTest {
    private lateinit var mapper: AppDetailsMapper

    @Before
    fun setUp() {
        mapper = AppDetailsMapper()
    }
    @Test
    fun toDomain() {
        val entity = AppDetailsEntity(
            id = "123",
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

        val result = mapper.toDomain(entity)

        assertEquals(entity.id, result.id)
        assertEquals(entity.name, result.name)
        assertEquals(entity.description, result.description)
        assertEquals(entity.iconUrl, result.iconUrl)
        assertEquals(entity.category, result.category)
        assertEquals(entity.isInWishlist, result.isInWishlist)
    }
    @Test
    fun toDomainWithNull() {
        val entity = AppDetailsEntity(
            id = "123",
            name = "Test App",
            developer = "Smit John",
            category = "Test Category",
            ageRating = 23,
            size = 4.6,
            iconUrl = "https://test.com/icon.png",
            screenshots = null,
            description = "Test Description",
            isInWishlist = true
        )

        val result = mapper.toDomain(entity)

        assertFalse(result.isInWishlist)
        assertNull(result.screenshotUrlList)
    }
    @Test
    fun toEntity() {
        val domain = AppDetail(
            id = "123",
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

        val result = mapper.toEntity(domain)

        assertEquals(domain.id, result.id)
        assertEquals(domain.name, result.name)
        assertEquals(domain.description, result.description)
        assertEquals(domain.iconUrl, result.iconUrl)
        assertEquals(domain.category, result.category)
        assertEquals(domain.isInWishlist, result.isInWishlist)
    }
    @Test
    fun toDomainAndEntity() {
        val original = AppDetail(
            id = "1",
            name = "Clean-App",
            developer = "Smit John",
            category = "Sport",
            ageRating = 23,
            size = 4.6,
            iconUrl = "https://test.com/clean.png",
            screenshotUrlList = null,
            description = "Clean App",
            isInWishlist = false
        )

        val entity = mapper.toEntity(original)
        val result = mapper.toDomain(entity)

        assertEquals(original, result)
    }
}