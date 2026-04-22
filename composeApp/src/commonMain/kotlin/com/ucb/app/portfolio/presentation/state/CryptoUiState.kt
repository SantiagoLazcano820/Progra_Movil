package com.ucb.app.portfolio.presentation.state

import com.ucb.app.portfolio.data.service.HoldingItem

data class CryptoUiState(
    val isLoading: Boolean = false,
    val totalBalance: String = "0.0",
    val list: List<HoldingItem> = emptyList(),
    val error: String? = null,
    val title: String = "Mi Portafolio Scrypt"
)