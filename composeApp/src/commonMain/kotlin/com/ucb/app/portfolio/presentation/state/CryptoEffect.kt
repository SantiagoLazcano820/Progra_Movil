package com.ucb.app.portfolio.presentation.state

sealed interface CryptoEffect {
    data class ShowToast(val message: String) : CryptoEffect
}