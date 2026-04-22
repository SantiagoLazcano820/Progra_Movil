package com.ucb.app.fakestore.data.mapper

import com.ucb.app.fakestore.data.dto.FakeStoreDto
import com.ucb.app.fakestore.data.dto.RatingDto
import com.ucb.app.fakestore.domain.model.RatingModel
import com.ucb.app.fakestore.domain.model.StoreModel

fun FakeStoreDto.toModel() = StoreModel (
    id = id,
    title = title,
    price = price,
    description = description,
    category = category,
    image = image,
    rating = rating?.toModel() ?: RatingModel(rate = 0.0, count = 0)
)

fun RatingDto.toModel() = RatingModel(
    rate = rate,
    count = count
)