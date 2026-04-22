package com.ucb.app

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.app.designsystem.theme.AppTheme
import com.app.designsystem.theme.DsTheme
import com.app.designsystem.theme.ThemeMode
import com.ucb.app.counter.presentation.screen.CounterScreen
import com.ucb.app.counter.presentation.viewmodel.CounterViewModel
import com.ucb.app.detail.presentation.screen.DetailScreen
import com.ucb.app.dollar.presentation.screen.DollarScreen
import com.ucb.app.github.presentation.screen.GithubScreen
import com.ucb.app.increment.presentation.screen.IncrementScreen
import com.ucb.app.increment.presentation.viewmodel.IncrementViewModel
import com.ucb.app.navigation.AppNavHost
import com.ucb.app.nm.login.presentation.screen.LoginScreen
import com.ucb.app.portfolio.presentation.screen.CryptoScreen
import com.ucb.app.product_detail.presentation.screen.ProductDetailScreen
import com.ucb.app.signin.presentation.screen.SigninScreen

//FAKESTORE
//@Composable
//@Preview
//fun App() {
//    val snackbarHostState = remember { SnackbarHostState() }
//    MaterialTheme(
//        //colorScheme = darkColorScheme()
//    ) {
//        Scaffold(
//            contentWindowInsets = WindowInsets.safeDrawing,
//            snackbarHost = { SnackbarHost(snackbarHostState) }
//        ) { paddingVaues ->
//            AppNavHost()
//        }
//
//    }
//}

//KMP_ROOM - FIREBASE
@Composable
@Preview
fun App() {
    MaterialTheme {
        //DollarScreen()
        CryptoScreen()
    }
}

//MAPA
//@Composable
//fun App(onOpenMap: () -> Unit) {
//    MaterialTheme {
//        Column(
//            modifier = Modifier.fillMaxSize(),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            Button(onClick = { onOpenMap() }) {
//                Text("Ver mi ubicación en tiempo real")
//            }
//        }
//    }
//}

//DESIGN SYSTEM
//@Composable
//fun App() {
//    DsTheme(mode = ThemeMode.DARK) {
//        Scaffold(
//            containerColor = AppTheme.colors.background
//        ) { paddingValues ->
//            Box(modifier = Modifier.padding(paddingValues)) {
//                GithubScreen()
//            }
//        }
//    }
//}
