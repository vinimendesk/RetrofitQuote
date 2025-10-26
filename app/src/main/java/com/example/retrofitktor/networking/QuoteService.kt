package com.example.retrofitktor.networking

import com.example.retrofitktor.model.QuoteResponse
import retrofit2.http.GET

interface QuoteService {

    @GET("random")
    suspend fun findQuote(): List<QuoteResponse>

}