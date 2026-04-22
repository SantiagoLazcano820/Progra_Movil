package com.ucb.app.portfolio.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "crypto_holdings")
data class CryptoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val amount: String,
    val price: Double
)