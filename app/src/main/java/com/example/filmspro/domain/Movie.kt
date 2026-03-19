package com.example.filmspro.domain

data class Movie(
    val id: Int,
    val title: String,
    val overview: String,
    val posterUrl: String,
    val backdropUrl: String,
    val rating: Double,
    val releaseDate: String,
    val videoUrl: String? = null,
    val isDownloaded: Boolean = false
)
