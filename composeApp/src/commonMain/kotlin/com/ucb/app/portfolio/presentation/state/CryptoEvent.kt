package com.ucb.app.portfolio.presentation.state

sealed interface CryptoEvent {
    data object OnLoad : CryptoEvent
    data object OnRefresh : CryptoEvent
    data class OnClickHolding(val name: String) : CryptoEvent
}