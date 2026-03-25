package com.example.android_retrofit.data

import com.example.android_retrofit.data.model.AppDetail
import com.example.android_retrofit.data.model.Catalog
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("catalog")
    suspend fun getCatalog(): List<Catalog>
    @GET("catalog/{id}")
    suspend fun getAppDetails(@Path("id") id: String): AppDetail
    companion object{
        const val URL = "http://185.103.109.134/"
    }
}