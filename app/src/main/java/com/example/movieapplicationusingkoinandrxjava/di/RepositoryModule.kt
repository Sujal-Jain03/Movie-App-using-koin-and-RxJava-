package com.example.movieapplicationusingkoinandrxjava.di

import com.example.movieapplicationusingkoinandrxjava.data.mapper.WatchMapper
import com.example.movieapplicationusingkoinandrxjava.data.repository.WatchRepository
import com.example.movieapplicationusingkoinandrxjava.data.repository.WatchRepositoryImpl
import org.koin.dsl.module

val RepositoryModule = module{
    single{ WatchMapper() }
    single<WatchRepository>{ WatchRepositoryImpl(get(), get()) }

}

