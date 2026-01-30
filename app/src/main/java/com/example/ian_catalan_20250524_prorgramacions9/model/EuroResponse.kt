package com.example.ian_catalan_20250524_prorgramacions9.model

data class EuroResponse(
    val serie: List<Serie>
) {
    data class Serie(val valor: Double)
}
