package com.ucb.app.portfolio.data.datasource

actual class FirebaseManager actual constructor() {

    actual suspend fun saveData(path: String, value: String) {
        TODO("Not yet implemented for iOS")
    }

    actual suspend fun fetchAndActivate(): Boolean {
        TODO("Remote Config not yet implemented for iOS")
    }

    actual fun getString(key: String): String {
        TODO("Remote Config not yet implemented for iOS")
    }
}