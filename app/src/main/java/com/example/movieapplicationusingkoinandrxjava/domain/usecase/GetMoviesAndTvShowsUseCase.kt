package com.example.movieapplicationusingkoinandrxjava.domain.usecase

import com.example.movieapplicationusingkoinandrxjava.data.model.WatchContent
import com.example.movieapplicationusingkoinandrxjava.data.repository.WatchRepository
import io.reactivex.rxjava3.core.Single

class GetMoviesAndTvShowsUseCase(private val repository: WatchRepository) {
    operator fun invoke(): Single<Pair<List<WatchContent>,List<WatchContent>>>{
        return repository.getMoviesAndTvSHows()

    }
}