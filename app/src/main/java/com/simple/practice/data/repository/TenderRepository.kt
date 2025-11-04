package com.simple.practice.data.repository

import com.simple.practice.data.remote.ApiService
import javax.inject.Inject

class TenderRepository @Inject constructor(
    private val apiService: ApiService
){
    suspend fun getTenders() = apiService.getTenders()
}