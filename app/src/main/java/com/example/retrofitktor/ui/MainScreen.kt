package com.example.retrofitktor.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.androidx.compose.koinViewModel

@Composable
fun MainScreen(
    quoteViewModel: QuoteViewModel = koinViewModel(),
    modifier: Modifier
) {

    val quoteUiState by quoteViewModel.uiState.collectAsState()

    Column(
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .background(color = Color.White)
            .fillMaxSize()
            .padding(16.dp)
    ) {

        val quote = quoteUiState.quoteTxt
        val author = quoteUiState.author

        when (quoteUiState.state) {

            State.loading -> {
                CircularProgressIndicator()
            }
            State.ok -> {

                // Texto para exibir a frase relaxante.
                Text(
                    text = quote,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier.height(40.dp))
                // Texto para exibir a frase relaxante.
                Text(
                    text = author,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center
                )

            }
            State.fail -> {
                Text(
                    text = quote,
                    color = Color.Red,
                    fontSize = 24.sp,
                    textAlign = TextAlign.Center
                )
            }
        }


        Spacer(modifier.height(40.dp))
        // Botão para chamar a requisição.
        Button(
            onClick = { quoteViewModel.fetchQuote() }
        ) {
            Text(text = "Clique aqui!")
        }
    }

}

@Preview
@Composable
fun MainScreenPreview() {
    /*MainScreen(Modifier)*/
}