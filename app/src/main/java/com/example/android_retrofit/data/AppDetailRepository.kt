package com.example.android_retrofit.data

import com.example.android_retrofit.data.model.AppDetail

interface AppDetailRepository {
    suspend fun getAppDetails(id: String): AppDetail
}