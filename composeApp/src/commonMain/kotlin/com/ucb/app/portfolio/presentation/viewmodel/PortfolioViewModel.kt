package com.ucb.app.portfolio.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ucb.app.portfolio.data.datasource.FirebaseManager
import com.ucb.app.portfolio.domain.usecase.GetCryptoPortfolioUseCase
import com.ucb.app.portfolio.presentation.state.CryptoEvent
import com.ucb.app.portfolio.presentation.state.CryptoUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


class PortfolioViewModel(
    private val getPortfolioUseCase: GetCryptoPortfolioUseCase,
    private val firebaseManager: FirebaseManager
) : ViewModel() {

    private val _state = MutableStateFlow(CryptoUiState())
    val state = _state.asStateFlow()

    init {
        onEvent(CryptoEvent.OnLoad)
        loadConfig()

        firebaseManager.subscribeToConfigUpdates {
            val newTitle = firebaseManager.getStringConfig("app_title")

            _state.update { it.copy(
                title = newTitle
            ) }
        }
    }

    fun onEvent(event: CryptoEvent) {
        when (event) {
            is CryptoEvent.OnLoad -> {
                loadFromFirebase()
            }
            is CryptoEvent.OnRefresh -> { 
                loadFromFirebase()
            }
            is CryptoEvent.OnClickHolding -> {
                println("Click en: ${event.name}")
            }
        }
    }

    private fun loadFromFirebase() {
        viewModelScope.launch {
            getPortfolioUseCase.invoke().collect { portfolio ->
                _state.update {
                    it.copy(
                        totalBalance = portfolio.totalBalance,
                        list = portfolio.items,
                        isLoading = false
                    )
                }
            }
        }
    }

    private fun loadConfig() {
         viewModelScope.launch {
            firebaseManager.fetchAndActivateConfig()

            val remoteTitle = firebaseManager.getStringConfig("app_title")

            if (remoteTitle.isNotEmpty()) {
                _state.update { it.copy(title = remoteTitle) }
            }
        }
    }
}
