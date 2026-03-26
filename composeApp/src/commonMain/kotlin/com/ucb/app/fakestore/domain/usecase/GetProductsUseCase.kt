package com.ucb.app.fakestore.domain.usecase

import com.ucb.app.fakestore.domain.model.StoreModel
import com.ucb.app.fakestore.domain.repository.FakeStoreRepository

class GetProductsUseCase (
    val repository: FakeStoreRepository
) {
    suspend operator fun invoke() : List<StoreModel> {
        return repository.getProducts()
    }
}