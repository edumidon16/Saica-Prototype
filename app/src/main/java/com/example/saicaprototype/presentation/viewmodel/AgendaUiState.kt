package com.example.saicaprototype.presentation.viewmodel

import com.example.saicaprototype.domain.model.AgendaItem

data class AgendaUiState(
    val isLoading: Boolean = false,
    val items: List<AgendaItem> = emptyList(),
    val errorMessage: String? = null
)