package com.ucb.app

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.ucb.app.firebase.getToken
import com.ucb.app.maps.presentation.screen.MapActivity
import com.ucb.app.portfolio.worker.PortfolioScheduler
import kotlinx.coroutines.launch

//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        enableEdgeToEdge()
//        super.onCreate(savedInstanceState)
//
//        setContent {
//            App()
//        }
//    }
//}

//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContent {
//            App(onOpenMap = {
//                val intent = Intent(this, MapActivity::class.java)
//                startActivity(intent)
//            })
//        }
//    }
//}

//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        // 1. Lógica del Token (Para el Logcat)
//        lifecycleScope.launch {
//            try {
//                val token = getToken()
//                Log.d("FCM_UCB", "TOKEN: $token")
//            } catch (e: Exception) {
//                Log.e("FCM_UCB", "Error al obtener token", e)
//            }
//        }
//
//        // 2. Revisar si la notificación traía algo (Para el Toast)
//        val dataFromNotification = intent.extras?.getString("screen")
//
//        setContent {
//            // Llamamos a tu App pasándole la lógica real de tu mapa antiguo
//            App(
//                onOpenMap = {
//                    // ESTA ES LA PARTE QUE HACÍA QUE FUNCIONARA TU MAPA
//                    val intent = Intent(this, MapActivity::class.java)
//                    startActivity(intent)
//                }
//            )
//
//            // 3. Mostrar mensaje si se abrió por notificación
//            if (dataFromNotification != null) {
//                Toast.makeText(this, "Recibido: $dataFromNotification", Toast.LENGTH_LONG).show()
//            }
//        }
//    }
//}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        PortfolioScheduler(this).scheduleCryptoUpdate()
        setContent {
            App()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    //App(onOpenMap = { })
    App()
}