package com.example.ian_catalan_20250524_prorgramacions9.network


import com.example.ian_catalan_20250524_prorgramacions9.model.EuroResponse
import retrofit2.http.GET

interface EuroApiService {
    @GET("euro")
    suspend fun getEuroValue(): EuroResponse

    companion object {
        const val BASE_URL = "https://mindicador.cl/api/"
    }
}
