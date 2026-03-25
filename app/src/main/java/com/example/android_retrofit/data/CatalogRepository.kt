package com.example.android_retrofit.data

import com.example.android_retrofit.data.model.Catalog
import kotlinx.coroutines.flow.Flow

interface CatalogRepository {
    suspend fun getCatalogList(): Flow<Result<List<Catalog>>>
}