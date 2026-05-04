package com.rendi.renditriyadi_produk_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rendi.renditriyadi_produk_app.data.Product
import com.rendi.renditriyadi_produk_app.data.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel(private val repository: ProductRepository) : ViewModel() {
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    private val _uiState = MutableStateFlow<UiState>(UiState.Idle)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    sealed class UiState {
        object Idle : UiState()
        object Loading : UiState()
        data class FormLoaded(val product: Product?) : UiState()
        data class Error(val message: String) : UiState()
    }

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                _products.value = repository.getAllProducts()
                _uiState.value = UiState.Idle
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Failed to load products")
            }
        }
    }

    fun loadProductForEdit(id: Int) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val product = repository.getProductById(id)
                _uiState.value = UiState.FormLoaded(product)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Failed to load product")
            }
        }
    }

    fun saveProduct(product: Product) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                if (product.id == 0) {
                    repository.insertProduct(product)
                } else {
                    repository.updateProduct(product)
                }
                loadProducts()
                _uiState.value = UiState.Idle
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Failed to save product")
            }
        }
    }

    fun resetState() {
        _uiState.value = UiState.Idle
    }

    fun deleteProduct(id: Int) {
        viewModelScope.launch {
            try {
                repository.deleteProduct(id)
                loadProducts()
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Failed to delete product")
            }
        }
    }
}
