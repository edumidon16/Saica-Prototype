package com.example.saicaprototype.domain.usecase

import com.example.saicaprototype.domain.model.AgendaItem
import com.example.saicaprototype.domain.repository.AgendaRepository
import javax.inject.Inject

class GetAgendaUseCase @Inject constructor(
    private val repository: AgendaRepository
){
    suspend operator fun invoke(): List<AgendaItem> {
        return repository.getAgenda()
    }
}