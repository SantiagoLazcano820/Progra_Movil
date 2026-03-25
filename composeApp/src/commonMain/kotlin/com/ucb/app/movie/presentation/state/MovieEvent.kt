package com.ucb.app.movie.presentation.state

import com.ucb.app.movie.domain.model.MovieModel

sealed interface MovieEvent {
    //object onCLick: MovieEvent
    data class OnClickStar(val rating: Int) : MovieEvent
    data class OnClickPhoto(val movie: MovieModel) : MovieEvent
}