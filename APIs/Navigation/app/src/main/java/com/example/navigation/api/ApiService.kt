package com.example.navigation.api

import com.example.navigation.data.PerturbingDataResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("datoperturbador")
    suspend fun getPerturbingData(): Response<PerturbingDataResponse>
}
