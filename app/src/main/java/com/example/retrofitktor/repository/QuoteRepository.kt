package com.example.retrofitktor.repository

import com.example.retrofitktor.model.QuoteResponse
import com.example.retrofitktor.networking.QuoteService

class QuoteRepository(
    private val quoteService: QuoteService
) {
    suspend fun findQuote(): QuoteResponse? {
        return quoteService.findQuote().firstOrNull()
    }
}