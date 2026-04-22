package com.ucb.app.portfolio.worker

import android.content.Context
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

class PortfolioScheduler(private val context: Context) {
    private val WORK_NAME = "portfolioUpdateWork"
    private val INTERVAL = 15L

    fun scheduleCryptoUpdate() {
        val request = PeriodicWorkRequest.Builder(
            CryptoUpdateWorker::class.java,
            INTERVAL,
            TimeUnit.MINUTES
        )
            .setConstraints(
                Constraints.Builder()
                    .setRequiredNetworkType(NetworkType.CONNECTED)
                    .build()
            ).build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }
}