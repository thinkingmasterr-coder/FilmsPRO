package com.example.filmspro.domain

import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    suspend fun getTrendingMovies(): Result<List<Movie>>
    suspend fun searchMovies(query: String): Result<List<Movie>>
    fun getDownloadedMovies(): Flow<List<Movie>>
}
