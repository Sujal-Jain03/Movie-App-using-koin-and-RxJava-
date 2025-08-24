package com.example.movieapplicationusingkoinandrxjava

import android.app.Application
import com.example.movieapplicationusingkoinandrxjava.di.appModule
import com.example.movieapplicationusingkoinandrxjava.di.RepositoryModule
import com.example.movieapplicationusingkoinandrxjava.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class WatchApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin{
            androidContext(this@WatchApplication)
            modules(appModule, networkModule, RepositoryModule)

        }
    }
}