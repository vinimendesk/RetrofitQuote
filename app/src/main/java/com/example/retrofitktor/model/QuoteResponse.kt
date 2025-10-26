package com.example.retrofitktor.model

import com.example.retrofitktor.ui.QuoteUiState
import kotlinx.serialization.SerialName
import  com.example.retrofitktor.ui.State
import com.google.gson.annotations.SerializedName
import com.squareup.moshi.Json

import kotlinx.serialization.Serializable
import retrofit2.http.Field

@Serializable
data class QuoteResponse(
    @SerializedName("q")
    private val quoteText: String,
    @SerializedName("a")
    private val author: String
) {
    fun toQuoteUiState() = QuoteUiState(
        state = State.ok,
        quoteTxt = quoteText,
        author = author
    )
}
