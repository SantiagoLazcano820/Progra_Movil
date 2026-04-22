package com.ucb.app.portfolio.domain.repository

import com.ucb.app.portfolio.data.service.CryptoModel
import kotlinx.coroutines.flow.Flow

interface PortfolioRepository {
    fun getPortfolioStream(): Flow<CryptoModel>
}