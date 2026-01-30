package com.example.ian_catalan_20250524_prorgramacions9

import android.content.Context
import com.example.ian_catalan_20250524_prorgramacions9.database.AppDatabase
import com.example.ian_catalan_20250524_prorgramacions9.model.Producto
import kotlinx.coroutines.runBlocking

object ProductoStorage {
    fun obtenerProductos(context: Context): List<Producto> = runBlocking {
        AppDatabase.getDatabase(context).productoDao().obtenerTodos()
    }
}
