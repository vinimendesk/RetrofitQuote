package com.example.retrofitktor.ui

data class QuoteUiState (
    val state: State = State.loading,
    val quoteTxt: String = "",
    val author: String = ""
)

enum class State() {
    loading,
    ok,
    fail
}