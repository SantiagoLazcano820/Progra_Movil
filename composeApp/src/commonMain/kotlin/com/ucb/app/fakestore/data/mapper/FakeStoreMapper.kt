package com.ucb.app.fakestore.data.mapper

import com.ucb.app.fakestore.data.dto.FakeStoreDto
import com.ucb.app.fakestore.data.dto.RatingDto
import com.ucb.app.fakestore.domain.model.RatingModel
import com.ucb.app.fakestore.domain.model.StoreModel
import kotlin.String

fun FakeStoreDto.toModel() = StoreModel (
    id = id,
    title = title,
    price = price,
    description = description,
    category = category,
    image = image,
    rating = rating.toModel()
)

fun RatingDto.toModel() = RatingModel(
    rate = rate,
    count = count
)