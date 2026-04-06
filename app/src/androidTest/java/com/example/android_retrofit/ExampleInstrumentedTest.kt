package com.example.android_retrofit

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.android_retrofit.data.local.AppDetailsEntity
import com.example.android_retrofit.data.local.AppDetailsMapper

import org.junit.Test
import org.junit.runner.RunWith

import org.junit.Assert.*
import org.junit.Before

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @Test
    fun useAppContext() {
        // Context of the app under test.
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.example.android_retrofit", appContext.packageName)
    }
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
}