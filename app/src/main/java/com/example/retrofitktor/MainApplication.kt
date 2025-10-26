package com.example.retrofitktor

import android.app.Application
import com.example.retrofitktor.di.appModule
import com.example.retrofitktor.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            // Opcional, mas recomendado para ver os logs de injeção
            androidLogger()
            // Passa o contexto da aplicação para o Koin
            androidContext(this@MainApplication)
            // Carrega todos os módulos que definimos
            modules(appModule, networkModule)
        }
    }
}
