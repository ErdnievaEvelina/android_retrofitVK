package com.example.android_retrofit.data

import com.example.android_retrofit.data.local.AppDatabase
import com.example.android_retrofit.data.local.AppDetailsMapper
import com.example.android_retrofit.data.model.AppDetail
import kotlinx.coroutines.Dispatchers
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
}