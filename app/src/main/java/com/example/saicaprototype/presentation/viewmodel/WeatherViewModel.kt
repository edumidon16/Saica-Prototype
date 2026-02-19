package com.example.saicaprototype.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.saicaprototype.domain.usecase.GetWeatherUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val getWeatherUseCase: GetWeatherUseCase
): ViewModel(){

    private val _uiState = MutableStateFlow(WeatherUiState(isLoading = true))
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    init{loadWeather()}

    fun loadWeather() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            runCatching { getWeatherUseCase() }
                .onSuccess { items ->
                    _uiState.value = WeatherUiState(isLoading = false, items = items)
                }
                .onFailure { t ->
                    _uiState.value = WeatherUiState(
                        isLoading = false,
                        items = emptyList(),
                        errorMessage = t.message ?: "Error uploading weather"
                    )
                }
        }
    }
}