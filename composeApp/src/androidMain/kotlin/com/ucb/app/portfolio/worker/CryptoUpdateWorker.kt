package com.ucb.app.portfolio.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.ucb.app.portfolio.domain.usecase.GetCryptoPortfolioUseCase
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import kotlinx.coroutines.flow.first

class CryptoUpdateWorker(
    appContext: Context,
    workerParameters: WorkerParameters
) : CoroutineWorker(appContext, workerParameters), KoinComponent {

    private val getCryptoPortfolioUseCase: GetCryptoPortfolioUseCase by inject()

    override suspend fun doWork(): Result {
        return try {
            android.util.Log.d("MI_WORKER", "Iniciando actualización de precios...")

            val portfolioData = getCryptoPortfolioUseCase.invoke().first()

            android.util.Log.d("MI_WORKER", "Portfolio obtenido con éxito. Balance total: ${portfolioData.totalBalance}")

            Result.success()
        } catch (e: Exception) {
            android.util.Log.d("MI_WORKER", "Error en la tarea: ${e.message}")
            Result.retry()
        }
    }
}