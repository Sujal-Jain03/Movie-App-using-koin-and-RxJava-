package com.example.movieapplicationusingkoinandrxjava.di

import org.koin.androidx.viewmodel.dsl.viewModel
import com.example.movieapplicationusingkoinandrxjava.WatchApplication
import com.example.movieapplicationusingkoinandrxjava.domain.usecase.GetContentDetailsUseCase
import com.example.movieapplicationusingkoinandrxjava.domain.usecase.GetMoviesAndTvShowsUseCase
import com.example.movieapplicationusingkoinandrxjava.presentation.details.DetailsViewModel
import com.example.movieapplicationusingkoinandrxjava.presentation.home.HomeViewModel
import org.koin.dsl.module

val appModule=module{

    factory{ GetContentDetailsUseCase(get()) }
    factory { GetMoviesAndTvShowsUseCase(get()) }

    viewModel{ HomeViewModel(get()) }
    viewModel{  DetailsViewModel(get()) }
}


