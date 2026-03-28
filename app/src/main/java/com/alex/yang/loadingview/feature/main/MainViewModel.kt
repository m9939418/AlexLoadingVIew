package com.alex.yang.loadingview.feature.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(

) : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()

    init {
        fetchApi()
    }

    fun fetchApi() = viewModelScope.launch {
        _uiState.update { it.copy(isLoading = true) }
        delay(2000)
        _uiState.update { it.copy(isLoading = false, data = "Hello World Activity") }
    }

    data class UiState(
        val isLoading: Boolean = false,
        val data: String? = null,
        val error: String? = null
    )
}