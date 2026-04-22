package com.ucb.app.fakestore.data.service

import com.ucb.app.fakestore.data.datasource.FakeStoreRemoteDatasource
import com.ucb.app.fakestore.data.dto.FakeStoreDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class FakeStoreService : FakeStoreRemoteDatasource {
    private val client = HttpClient{
        install(ContentNegotiation) {
            json(
                Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                }
            )
        }
    }

//    override suspend fun getList(): List<FakeStoreDto> {
//        val response = client.get("https://fakestoreapi.com/products")
//        try {
//            val body: List<FakeStoreDto> = response.body()
//            return body
//        } catch (e: Exception) {
//            throw e
//        }
//    }
    override suspend fun getList(): List<FakeStoreDto> {
        // Usando el formato de GitHub: llamada directa y casteo con .body<T>()
        val response = client.get("https://fakestoreapi.com/products")
        return try {
            response.body<List<FakeStoreDto>>()
        } catch (e: Exception) {
            throw e
        }
    }
}