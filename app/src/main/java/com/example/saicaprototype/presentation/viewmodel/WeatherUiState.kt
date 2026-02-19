package com.example.saicaprototype.presentation.viewmodel

import com.example.saicaprototype.domain.model.WeatherItem

data class WeatherUiState(
    val isLoading: Boolean = false,
    val items: List<WeatherItem> = emptyList(),
    val errorMessage: String? = null
)