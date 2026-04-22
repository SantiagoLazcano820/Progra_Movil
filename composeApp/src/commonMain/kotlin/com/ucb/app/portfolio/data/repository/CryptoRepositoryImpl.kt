package com.ucb.app.portfolio.data.repository

import com.ucb.app.portfolio.data.mapper.toModel
import com.ucb.app.portfolio.data.service.CryptoModel
import com.ucb.app.portfolio.data.service.CryptoService
import com.ucb.app.portfolio.domain.repository.PortfolioRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CryptoRepositoryImpl(
    private val service: CryptoService
) : PortfolioRepository { // Asegúrate de que la interfaz en Domain coincida

    // Eliminamos 'suspend' porque un Flow no necesita ser suspendido al crearse
    override fun getPortfolioStream(): Flow<CryptoModel> {
        return service.getPortfolioFlow().map { dto ->
            dto.toModel() // Convertimos el DTO a Model en tiempo real
        }
    }
}