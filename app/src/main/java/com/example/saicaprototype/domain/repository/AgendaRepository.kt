package com.example.saicaprototype.domain.repository

import com.example.saicaprototype.domain.model.AgendaItem

interface AgendaRepository {
    suspend fun getAgenda(): List<AgendaItem>
    suspend fun getAgendaItem(id: String): AgendaItem?
}