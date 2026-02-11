package com.example.saicaprototype.presentation.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.saicaprototype.domain.usecase.GetAgendaUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AgendaViewModel @Inject constructor(
    private val getAgendaUseCase: GetAgendaUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow(AgendaUiState(isLoading = true))
    val uiState : StateFlow<AgendaUiState> = _uiState.asStateFlow()

    init {loadAgenda()}

    fun loadAgenda(){
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

            runCatching { getAgendaUseCase() }
                .onSuccess { items ->
                    _uiState.value = AgendaUiState(isLoading = false, items = items)
                }
                .onFailure { t ->
                    _uiState.value = AgendaUiState(
                        isLoading = false,
                        items = emptyList(),
                        errorMessage = t.message ?: "Error cargando agenda"
                    )
                }
        }
    }
}