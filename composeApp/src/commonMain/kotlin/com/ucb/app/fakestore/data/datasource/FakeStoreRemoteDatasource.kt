package com.ucb.app.fakestore.data.datasource

import com.ucb.app.fakestore.data.dto.FakeStoreDto

interface FakeStoreRemoteDatasource {
    suspend fun getList(): List<FakeStoreDto>
}