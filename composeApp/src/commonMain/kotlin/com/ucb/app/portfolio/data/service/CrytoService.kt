package com.ucb.app.portfolio.data.service

import com.ucb.app.portfolio.data.datasource.FirebaseManager
import com.ucb.app.portfolio.data.dto.HoldingDto
import com.ucb.app.portfolio.data.dto.PortfolioDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class CryptoService(private val firebaseManager: FirebaseManager) {

    fun getPortfolioFlow(): Flow<PortfolioDto> {
        return firebaseManager.observeData("portfolio/total_balance")
            .combine(firebaseManager.observeHoldings("portfolio")) { balance, holdings ->
                PortfolioDto(
                    total_balance = balance?.toDoubleOrNull() ?: 0.0,
                    holdings = holdings
                )
            }
    }

    suspend fun getWelcomeMessage(): String {
        firebaseManager.fetchAndActivateConfig()
        return firebaseManager.getStringConfig("app_title")
    }
}