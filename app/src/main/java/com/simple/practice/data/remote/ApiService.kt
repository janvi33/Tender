package com.simple.practice.data.remote

import com.simple.practice.data.model.TenderModel
import retrofit2.http.GET
import retrofit2.Response


interface ApiService {
    @GET("tenders")
    suspend fun getTenders(): Response<TenderModel>
}