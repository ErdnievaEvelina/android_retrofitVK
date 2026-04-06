package com.example.android_retrofit.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDetailsDao {
    @Query("SELECT * FROM app_details WHERE id = :id")
    fun observeAppDetails(id: String): Flow<AppDetailsEntity?>

    // Для одноразового получения данных (suspend)
    @Query("SELECT * FROM app_details WHERE id = :id")
    suspend fun getAppDetails(id: String): AppDetailsEntity?

    // Для вставки/обновления
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAppDetails(appDetails: AppDetailsEntity)

    // Для обновления статуса wishlist
    @Query("UPDATE app_details SET isInWishlist = :isInWishlist WHERE id = :id")
    suspend fun updateWishlistStatus(id: String, isInWishlist: Boolean)
}