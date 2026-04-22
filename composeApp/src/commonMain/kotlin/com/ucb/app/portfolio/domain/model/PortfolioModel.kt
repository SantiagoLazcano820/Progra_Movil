package com.ucb.app.portfolio.data.service

data class CryptoModel(
    val totalBalance: String,
    val items: List<HoldingItem>
)

data class HoldingItem(
    val name: String,
    val amount: String,
    val price: String
)