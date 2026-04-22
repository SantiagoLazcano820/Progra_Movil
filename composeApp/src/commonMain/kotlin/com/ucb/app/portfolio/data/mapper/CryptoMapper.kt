package com.ucb.app.portfolio.data.mapper

import com.ucb.app.portfolio.data.dto.HoldingDto
import com.ucb.app.portfolio.data.dto.PortfolioDto
import com.ucb.app.portfolio.data.service.CryptoModel
import com.ucb.app.portfolio.data.service.HoldingItem

fun PortfolioDto.toModel() = CryptoModel(
    totalBalance = this.total_balance?.toString() ?: "0.0",
    items = this.holdings?.map { it.toModel() } ?: emptyList()
)

fun HoldingDto.toModel() = HoldingItem(
    name = this.name ?: "Unknown",
    amount = this.amount ?: "0.0",
    price = this.value?.toString() ?: "0.0"
)