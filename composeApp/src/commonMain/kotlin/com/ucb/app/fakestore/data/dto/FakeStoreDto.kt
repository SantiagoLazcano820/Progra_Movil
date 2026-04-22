package com.ucb.app.fakestore.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class FakeStoreDto (
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val rating: RatingDto? = null
)
@Serializable
data class RatingDto (
    val rate: Double,
    val count: Int
)