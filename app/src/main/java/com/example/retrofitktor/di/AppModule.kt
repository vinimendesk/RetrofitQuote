package com.example.retrofitktor.di

import com.example.retrofitktor.networking.QuoteService
import com.example.retrofitktor.repository.QuoteRepository
import com.example.retrofitktor.ui.QuoteViewModel
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.squareup.moshi.Moshi
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.core.module.dsl.singleOf
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.moshi.MoshiConverterFactory


val appModule = module {
    single {
        QuoteRepository(get())
    }

    viewModel {
        QuoteViewModel(get())
    }
}

val networkModule = module{

    // Módulo responsável por ler a requisição e enviar ao Logcat
    single {
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    // Módulo responsável pela requisição (client)
    single {
        OkHttpClient.Builder()
            .addInterceptor(get<HttpLoggingInterceptor>())
            .build()
    }

    // Módulo responsável por traduzir a requisição para objetos kotlin.
    single {

        Retrofit.Builder()
            .baseUrl("https://zenquotes.io/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(get<OkHttpClient>())
            .build()
    }

    // A função da API.
    single {
        get<Retrofit>().create(QuoteService::class.java)
    }
}