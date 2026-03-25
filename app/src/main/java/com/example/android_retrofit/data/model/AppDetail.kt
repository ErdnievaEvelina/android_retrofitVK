package com.example.android_retrofit.data.model

data class AppDetail (
    val id: String,
    val name: String,
    val developer: String?,
    val category: String?,
    val ageRating: String?,
    val size: Double?,
    val iconUrl: Int?,
    val screenshotUrlList: List<String>,
    val description:String?,

)