package com.example.android_retrofit.data.local

import com.example.android_retrofit.data.model.AppDetail

class AppDetailsMapper {

    fun toEntity(domain: AppDetail): AppDetailsEntity = AppDetailsEntity(
        id = domain.id,
        name = domain.name,
        developer = domain.developer,
        category = domain.category,
        ageRating = domain.ageRating,
        size = domain.size,
        iconUrl = domain.iconUrl,
        screenshots = null,
        description = domain.description,
        isInWishlist = domain.isInWishlist
    )

    fun toDomain(entity: AppDetailsEntity): AppDetail = AppDetail(
        id = entity.id,
        name = entity.name,
        developer = entity.developer,
        category = entity.category,
        ageRating = entity.ageRating,
        size = entity.size,
        iconUrl = entity.iconUrl,
        screenshotUrlList = null,
        description = entity.description,
        isInWishlist = entity.isInWishlist
    )
}