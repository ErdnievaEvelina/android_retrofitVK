package com.example.android_retrofit.data

import com.example.android_retrofit.data.local.AppDatabase
import com.example.android_retrofit.data.local.AppDetailsMapper
import com.example.android_retrofit.data.model.AppDetail
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.io.IOException

class AppDetailRepositoryImpl(
    private val apiService: ApiService,
    private val database: AppDatabase,
    private val mapper: AppDetailsMapper
): AppDetailRepository {
    override suspend fun getAppDetails(id: String): AppDetail {
        return withContext(Dispatchers.IO) {
            val entity = database.appDetailsDao().getAppDetails(id)

            if (entity != null) {
                mapper.toDomain(entity)
            } else {
                try {
                    val appDetail = apiService.getAppDetails(id)
                    val newEntity = mapper.toEntity(appDetail)
                    database.appDetailsDao().insertAppDetails(newEntity)

                    appDetail
                } catch (e: IOException) {
                    throw e
                } catch (e: Exception) {
                    throw e
                }
            }
        }
    }

    override suspend fun toggleWishlist(id: String) {
        withContext(Dispatchers.IO) {
            val currentEntity = database.appDetailsDao().getAppDetails(id)
            currentEntity?.let {
                val newStatus = !it.isInWishlist
                database.appDetailsDao().updateWishlistStatus(id, newStatus)
            }
        }
    }

    override fun observeAppDetails(id: String): Flow<AppDetail> {
        return database.appDetailsDao().observeAppDetails(id)
            .map { entity ->
                if (entity != null) {
                    mapper.toDomain(entity)
                } else {
                    throw IllegalStateException("App details not found in DB")
                }
            }
    }
}