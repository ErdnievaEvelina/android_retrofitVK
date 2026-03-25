package com.example.android_retrofit.presentation
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android_retrofit.data.CatalogRepositoryImpl
import com.example.android_retrofit.data.Result
import com.example.android_retrofit.data.model.Catalog
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class CatalogViewModel(
    private val repository: CatalogRepositoryImpl
): ViewModel() {
    private val _catalog = MutableStateFlow<List<Catalog>>(emptyList())
    val catalog = _catalog.asStateFlow()
    private val _showError = Channel<Boolean>()
    val showError = _showError.receiveAsFlow()

    init {
        loadCatalog()
    }

    fun loadCatalog() {
        viewModelScope.launch {
            repository.getCatalogList().collectLatest { result ->
                when (result) {
                    is Result.Error -> {
                        _showError.send(true)
                    }

                    is Result.Success -> {
                        val data = result.data

                        if (data != null) {

                            _catalog.value = data
                        }

                    }
                }
            }
        }
    }
}
