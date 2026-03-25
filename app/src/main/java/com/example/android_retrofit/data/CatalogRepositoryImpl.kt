package com.example.android_retrofit.data

import com.example.android_retrofit.data.model.Catalog
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException
import retrofit2.HttpException

class CatalogRepositoryImpl(
    private val apiService: ApiService
): CatalogRepository{
    override suspend fun getCatalogList(): Flow<Result<List<Catalog>>> {
        return flow {
            val catalogFromApi = try{
                apiService.getCatalog()

            }catch(e: IOException){
                e.printStackTrace()
                emit(Result.Error(message= "Error loading,${e.message}"))
                return@flow
            }catch(e: HttpException){
                e.printStackTrace()
                emit(Result.Error(message= "Error http, ${e.message}"))
                return@flow
            }
            emit(Result.Success(catalogFromApi))

        }
    }

}