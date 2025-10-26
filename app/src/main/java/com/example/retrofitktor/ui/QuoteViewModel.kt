package com.example.retrofitktor.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitktor.repository.QuoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class QuoteViewModel(
    private val quoteRepository: QuoteRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuoteUiState())

    val uiState =_uiState.asStateFlow()

    // Requisição da Quote
    fun fetchQuote() {
        // viewModelScope garante que a corrotina será cancelada se o ViewModel for Destruído.
        viewModelScope.launch {
            _uiState.update { it.copy(state = State.loading) }

            try {
                // Busca os dados no repositório.
                val quote = quoteRepository.findQuote()

                quote?.let {
                    _uiState.update { quote.toQuoteUiState() }
                } ?: run {
                    _uiState.update { it.copy(
                        state = State.fail,
                        quoteTxt = "Nenhuma mensagem encontrada.",
                        author = ""
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        state = State.fail,
                        quoteTxt = "Falha ao buscar mensagem: ${e.message}",
                        author = ""
                    )
                }
            }
        }
    }

}