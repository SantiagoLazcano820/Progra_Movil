package com.ucb.app.fakestore.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ucb.app.fakestore.domain.model.RatingModel
import com.ucb.app.fakestore.domain.model.StoreModel
import com.ucb.app.fakestore.domain.usecase.GetProductsUseCase
import com.ucb.app.fakestore.presentation.state.FakeStoreEffect
import com.ucb.app.fakestore.presentation.state.FakeStoreEvent
import com.ucb.app.fakestore.presentation.state.FakeStoreState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FakeStoreViewModel (
    private val getProductsUseCase: GetProductsUseCase
): ViewModel() {
    private val _state = MutableStateFlow(FakeStoreState())
    val state = _state.asStateFlow()

    private val _effect = Channel<FakeStoreEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: FakeStoreEvent) {
        when (event) {
            FakeStoreEvent.OnLoad -> loadStore()
            FakeStoreEvent.OnRefresh -> loadStore()
        }
    }

//    private fun loadStore() {
//        viewModelScope.launch {
//            _state.update {
//                it.copy(isLoading = true)
//            }
//            val products = getProductsUseCase()
//            _state.update {
//                it.copy(
//                    isLoading = false,
//                    stores = products
//                )
//            }
//        }
//    }
    private fun loadStore() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                // Forzamos que la llamada al UseCase ocurra en el hilo de IO
                val products = withContext(Dispatchers.Default) {
                    getProductsUseCase()
                }
                _state.update { it.copy(isLoading = false, stores = products) }
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
}