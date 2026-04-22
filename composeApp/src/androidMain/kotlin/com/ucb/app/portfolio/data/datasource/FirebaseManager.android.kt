package com.ucb.app.portfolio.data.datasource

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.remoteconfig.ConfigUpdate
import com.google.firebase.remoteconfig.ConfigUpdateListener
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException
import com.google.firebase.remoteconfig.remoteConfigSettings
import com.ucb.app.portfolio.data.dto.HoldingDto
import com.ucb.app.portfolio.data.dto.PortfolioDto
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await


actual class FirebaseManager actual constructor(){
    private val database = FirebaseDatabase.getInstance().reference
    
    // Función para escuchar cambios en tiempo real
    actual fun observeData(path: String): Flow<String?> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                // Cada vez que algo cambie en Firebase, enviamos el nuevo valor
                trySend(snapshot.value?.toString())
            }

            override fun onCancelled(error: DatabaseError) {
                // Cerramos el canal si hay un error en Firebase
                close(error.toException())
            }
        }
        database.child(path).addValueEventListener(listener)
        awaitClose { database.child(path).removeEventListener(listener) }
    }

    actual fun observeHoldings(path: String): Flow<List<HoldingDto>> = callbackFlow {
        val listener = object : ValueEventListener {
            // En el listener del FirebaseManager
            override fun onDataChange(snapshot: DataSnapshot) {
                val holdingsList = mutableListOf<HoldingDto>()

                // Si el path que pasas es "portfolio", entra a "holdings"
                // Si el path ya es "portfolio/holdings", quita el .child("holdings")
                snapshot.child("holdings").children.forEach { child ->
                    val item = child.getValue(HoldingDto::class.java)
                    if (item != null) holdingsList.add(item)
                }

                trySend(holdingsList) // <--- AHORA SÍ: Enviamos la lista que prometimos en el expect
            }
            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        database.child(path).addValueEventListener(listener)
        awaitClose { database.child(path).removeEventListener(listener) }
    }

    actual suspend fun getData(path: String): String? {
        return try {
            val snapshot = database.child(path).get().await()
            snapshot.value?.toString()
        } catch (e: Exception) {
            null
        }
    }

    actual suspend fun getHoldings(path: String): List<HoldingDto> {
        return try {
            val snapshot = database.child(path).get().await()
            snapshot.children.mapNotNull { child ->
                child.getValue(HoldingDto::class.java)
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    actual suspend fun saveData(path: String, value: String) {
        database.child(path).setValue(value).await()
    }

    //Firebase remote config

//    private val remoteConfig: FirebaseRemoteConfig = FirebaseRemoteConfig.getInstance()
//    init {
//        val configSettings = remoteConfigSettings {
//            minimumFetchIntervalInSeconds = 3600 // Tiempo en que busca cambios (1 hora)
//        }
//        remoteConfig.setConfigSettingsAsync(configSettings)
//        // Valores por defecto si no hay internet
//        remoteConfig.setDefaultsAsync(mapOf("welcome_message" to "Hola por defecto"))
//    }
//    actual suspend fun fetchAndActivate(): Boolean {
//        return try {
//            remoteConfig.fetchAndActivate().await()
//        } catch (e: Exception) {
//            false
//        }
//    }
//
//    actual fun getString(key: String): String {
//        return remoteConfig.getString(key)
//    }
    private val remoteConfig = FirebaseRemoteConfig.getInstance()

    init {
        val configSettings = remoteConfigSettings {
            minimumFetchIntervalInSeconds = 2
        }
        remoteConfig.setConfigSettingsAsync(configSettings)
    }

    actual suspend fun fetchAndActivateConfig(): Boolean {
        return remoteConfig.fetchAndActivate().await()
    }

    actual fun getStringConfig(key: String): String = remoteConfig.getString(key)

    actual fun getDoubleConfig(key: String): Double = remoteConfig.getDouble(key)

    actual fun subscribeToConfigUpdates(onUpdate: (String) -> Unit) {
        remoteConfig.addOnConfigUpdateListener(object : ConfigUpdateListener {
            override fun onUpdate(configUpdate: ConfigUpdate) {
                remoteConfig.activate().addOnCompleteListener {
                    if (it.isSuccessful) {
                        onUpdate("Configuración actualizada")
                    }
                }
            }

            override fun onError(error: FirebaseRemoteConfigException) {
                println("Error en tiempo real de Config: ${error.message}")
            }
        })
    }
}
