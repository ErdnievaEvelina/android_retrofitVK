package com.example.android_retrofit.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android_retrofit.data.AppDetailRepository
import com.example.android_retrofit.data.model.AppDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

class AppDetailsViewModel(
    private val repository: AppDetailRepository
) : ViewModel() {

    private val _appDetails = MutableStateFlow<AppDetail?>(null)
    val appDetails = _appDetails.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private var currentAppId: String = ""

    fun loadAppDetails(appId: String) {
        currentAppId = appId
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val details = repository.getAppDetails(appId)
                _appDetails.value = details
                _isLoading.value = false
            } catch (e: IOException) {
                _error.value = "Network error: ${e.message}"
            } catch (e: Exception) {
                _error.value = "Error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun retry() {
        if (currentAppId.isNotEmpty()) {
            loadAppDetails(currentAppId)
        }
    }
}