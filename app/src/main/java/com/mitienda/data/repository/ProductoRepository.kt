package com.mitienda.data.repository

import com.mitienda.data.local.Producto
import com.mitienda.data.local.ProductoDao
import kotlinx.coroutines.flow.Flow

class ProductoRepository(private val dao: ProductoDao) {

    fun getAll(): Flow<List<Producto>> = dao.getAll()

    fun search(query: String): Flow<List<Producto>> = dao.search("%$query%")

    suspend fun insert(producto: Producto): Boolean {
        if (dao.countByCodigo(producto.codigoBarras) > 0) return false
        dao.insert(producto)
        return true
    }

    suspend fun update(producto: Producto) = dao.update(producto)

    suspend fun delete(producto: Producto) = dao.delete(producto)

    suspend fun getById(id: Int) = dao.getById(id)
}