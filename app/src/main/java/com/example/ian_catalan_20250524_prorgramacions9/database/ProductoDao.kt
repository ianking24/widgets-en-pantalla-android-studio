package com.example.ian_catalan_20250524_prorgramacions9.database

import androidx.room.*
import com.example.ian_catalan_20250524_prorgramacions9.model.Producto

@Dao
interface ProductoDao {
    @Query("SELECT * FROM Producto")
    suspend fun obtenerTodos(): List<Producto>

    @Insert
    suspend fun insertar(producto: Producto)

    @Delete
    suspend fun eliminar(producto: Producto)
}
