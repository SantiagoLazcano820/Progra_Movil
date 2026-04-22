package com.ucb.app.portfolio.data.datasource

import com.ucb.app.portfolio.data.dto.HoldingDto
import kotlinx.coroutines.flow.Flow

expect class FirebaseManager() {
    //Firebase
    suspend fun saveData(path: String, value: String)
    fun observeData(path: String): Flow<String?>
    fun observeHoldings(path: String): Flow<List<HoldingDto>>

    suspend fun getData(path: String): String?
    suspend fun getHoldings(path: String): List<HoldingDto>


    // Firebase remote Config
//    suspend fun fetchAndActivate(): Boolean
//    fun getString(key: String): String
    fun getStringConfig(key: String): String
    fun getDoubleConfig(key: String): Double

    suspend fun fetchAndActivateConfig(): Boolean
    fun subscribeToConfigUpdates(onUpdate: (String) -> Unit)
}