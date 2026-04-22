package com.ucb.app.portfolio.domain.usecase

import com.ucb.app.portfolio.data.service.CryptoModel
import com.ucb.app.portfolio.domain.repository.PortfolioRepository
import kotlinx.coroutines.flow.Flow

class GetCryptoPortfolioUseCase(private val repository: PortfolioRepository) {
    fun invoke(): Flow<CryptoModel> = repository.getPortfolioStream()
}