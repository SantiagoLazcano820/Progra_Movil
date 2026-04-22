package com.ucb.app.core.data.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.ucb.app.movie.domain.usecase.GetMoviesUseCase
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class LogUploadWorker(
    appContext: Context,
    workerParameters: WorkerParameters
) : CoroutineWorker(appContext, workerParameters), KoinComponent {

    private val getMoviesUseCase: GetMoviesUseCase by inject()

    override suspend fun doWork(): Result {
        println("ejecutar instrucción para subir datos")

        // Usamos runCatching para que devuelva un Result y poder usar .fold como el docente
        val response = runCatching { getMoviesUseCase.invoke() }

        return response.fold(
            onFailure = {
                Result.failure()
            },
            onSuccess = {
                println("datos subidos ${it.size}")
                Result.success()
            }
        )
    }
}

//class LogUploadWorker(
//    appContext: Context,
//    workerParameters: WorkerParameters
//) : CoroutineWorker(appContext, workerParameters) , KoinComponent {
//
//
//    private val fetchPopularMoviesUseCase: FetchPopularMoviesUseCase by inject()
//
//
//    override suspend fun doWork(): Result {
//
//
//        println("ejecutar instrucción para subir datos")
//        val response = fetchPopularMoviesUseCase.invoke()
//        response.fold(
//            onFailure = {
//                return Result.failure()
//            },
//            onSuccess = {
//                println("datos subidos ${it.size}")
//                return Result.success()
//            }
//        )
//
//
//    }
//}
