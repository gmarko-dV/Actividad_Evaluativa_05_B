package com.mitienda.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductoDao {

    @Query("SELECT * FROM producto ORDER BY nombre ASC")
    fun getAll(): Flow<List<Producto>>

    @Query("SELECT * FROM producto WHERE nombre LIKE :query OR categoria LIKE :query ORDER BY nombre ASC")
    fun search(query: String): Flow<List<Producto>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(producto: Producto)

    @Update
    suspend fun update(producto: Producto)

    @Delete
    suspend fun delete(producto: Producto)

    @Query("SELECT COUNT(*) FROM producto WHERE codigoBarras = :codigo")
    suspend fun countByCodigo(codigo: String): Int

    @Query("SELECT * FROM producto WHERE idProducto = :id LIMIT 1")
    suspend fun getById(id: Int): Producto?
}