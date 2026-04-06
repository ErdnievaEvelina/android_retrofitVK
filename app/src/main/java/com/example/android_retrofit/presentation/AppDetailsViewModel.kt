package com.example.android_retrofit.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android_retrofit.data.AppDetailRepository
import com.example.android_retrofit.data.model.AppDetail
import com.example.android_retrofit.domain.usecase.GetAppDetailsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import java.io.IOException

sealed class AppDetailsState {
    object Loading : AppDetailsState()
    data class Content(
        val appDetails: AppDetail,
        val descriptionCollapsed: Boolean = true
    ) : AppDetailsState()
    object Error : AppDetailsState()
}
class AppDetailsViewModel(
    private val getAppDetailsUseCase: GetAppDetailsUseCase,
    private val appId: String
) : ViewModel() {

    private val _state = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val state = _state.asStateFlow()

    init {
        observeAppDetails()
        loadAppDetails()
    }
    private fun observeAppDetails() {
        viewModelScope.launch {
            getAppDetailsUseCase.observeAppDetails(appId)
                .catch { e ->
                    _state.value = AppDetailsState.Error
                }
                .collect { appDetails ->
                    val currentState = _state.value
                    val isDescriptionCollapsed = if (currentState is AppDetailsState.Content) {
                        currentState.descriptionCollapsed
                    } else {
                        true
                    }

                    _state.value = AppDetailsState.Content(
                        appDetails = appDetails,
                        descriptionCollapsed = isDescriptionCollapsed
                    )
                }
        }
    }
    private fun loadAppDetails() {
        viewModelScope.launch {
            try {
                getAppDetailsUseCase(appId)  // ← вызов UseCase
                // Данные уже придут через observeAppDetails
            } catch (e: IOException) {
                _state.value = AppDetailsState.Error
            } catch (e: Exception) {
                _state.value = AppDetailsState.Error
            }
        }
    }

    // 3. Переключение wishlist
    fun toggleWishlist() {
        viewModelScope.launch {
            getAppDetailsUseCase.toggleWishlist(appId)  // ← вызов UseCase
            // Состояние обновится автоматически через observeAppDetails
        }
    }
    fun toggleDescription() {
        val currentState = _state.value
        if (currentState is AppDetailsState.Content) {
            _state.value = currentState.copy(
                descriptionCollapsed = !currentState.descriptionCollapsed
            )
        }
    }
}