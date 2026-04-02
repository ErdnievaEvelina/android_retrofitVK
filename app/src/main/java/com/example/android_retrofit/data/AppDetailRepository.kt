package com.example.android_retrofit.data

import com.example.android_retrofit.data.model.AppDetail
import kotlinx.coroutines.flow.Flow

interface AppDetailRepository {
    suspend fun getAppDetails(id: String): AppDetail
    suspend fun toggleWishlist(id: String)
    fun observeAppDetails(id: String): Flow<AppDetail>
}