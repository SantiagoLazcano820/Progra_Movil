package com.ucb.app.portfolio.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PortfolioDto(
    val total_balance: Double? = 0.0,
    val holdings: List<HoldingDto>? = emptyList()
)

@Serializable
data class HoldingDto(
    val name: String? = "",
    val amount: String? = "",
    val value: Double? = 0.0
)