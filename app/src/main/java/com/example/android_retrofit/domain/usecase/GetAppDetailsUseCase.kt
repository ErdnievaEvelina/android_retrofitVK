package com.example.android_retrofit.domain.usecase

import com.example.android_retrofit.data.AppDetailRepository
import com.example.android_retrofit.data.model.AppDetail
import kotlinx.coroutines.flow.Flow

class GetAppDetailsUseCase(
    private val repository: AppDetailRepository
) {

    suspend operator fun invoke(id: String): AppDetail {
        require(id.isNotBlank()) { "App id cannot be blank" }
        return repository.getAppDetails(id)
    }

    fun observeAppDetails(id: String): Flow<AppDetail> {
        return repository.observeAppDetails(id)
    }

    suspend fun toggleWishlist(id: String) {
        repository.toggleWishlist(id)
    }
}