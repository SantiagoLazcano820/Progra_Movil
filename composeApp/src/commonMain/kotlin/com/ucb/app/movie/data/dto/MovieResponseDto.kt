package com.ucb.app.movie.data.dto

import kotlinx.serialization.Serializable

//@Serializable
//data class MovieResponseDto(
//    val results: List<MovieDto>
//)

@Serializable
data class MovieResponseDto (
    var results: List<MovieDto>
)

