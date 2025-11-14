package com.mitienda.ui.theme

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.mitienda.data.local.AppDatabase
import com.mitienda.data.local.Producto
import com.mitienda.data.repository.ProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProductoViewModel(application: Application) : AndroidViewModel(application) {

    private val db = Room.databaseBuilder(
        application,
        AppDatabase::class.java,
        "productos.db"
    ).build()

    private val repo = ProductoRepository(db.productoDao())

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val productos = _searchQuery.flatMapLatest { q ->
        if (q.isEmpty()) repo.getAll() else repo.search(q)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun addProducto(prod: Producto, onFail: () -> Unit) {
        viewModelScope.launch {
            val ok = repo.insert(prod)
            if (!ok) onFail()
        }
    }

    fun updateProducto(prod: Producto) = viewModelScope.launch { repo.update(prod) }

    fun deleteProducto(prod: Producto) = viewModelScope.launch { repo.delete(prod) }

    suspend fun getProducto(id: Int) = repo.getById(id)
}