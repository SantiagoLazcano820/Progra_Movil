package com.ucb.app.fakestore.data.repository

import com.ucb.app.fakestore.data.datasource.FakeStoreRemoteDatasource
import com.ucb.app.fakestore.data.mapper.toModel
import com.ucb.app.fakestore.domain.model.StoreModel
import com.ucb.app.fakestore.domain.repository.FakeStoreRepository

class FakeStoreRepositoryImpl (
    val service: FakeStoreRemoteDatasource
) : FakeStoreRepository {
    override suspend fun getProducts(): List<StoreModel> {
        val response = service.getList()
        return response.map { it.toModel() }
    }
}