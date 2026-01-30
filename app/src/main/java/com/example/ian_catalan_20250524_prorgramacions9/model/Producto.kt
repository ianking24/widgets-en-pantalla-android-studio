package com.example.ian_catalan_20250524_prorgramacions9.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Producto(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val cantidad: Int,
    val precioEuro: Double,
    val precioCLP: Double,
    val lugarExportacion: String
)
