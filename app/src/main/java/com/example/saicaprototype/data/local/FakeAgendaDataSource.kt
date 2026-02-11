package com.example.saicaprototype.data.local

import com.example.saicaprototype.domain.model.AgendaItem
import java.time.LocalDateTime
import javax.inject.Inject

class FakeAgendaDataSource @Inject constructor() {

    private val items = listOf(
        AgendaItem(
            id = "1",
            title = "Bienvenida y apertura",
            start = LocalDateTime.of(2026, 10, 3, 18, 0),
            end = LocalDateTime.of(2026, 10, 3, 18, 30),
            location = "Hotel - Sala Principal",
            description = "Introducción del fin de semana y presentación general."
        ),
        AgendaItem(
            id = "2",
            title = "Cena de bienvenida",
            start = LocalDateTime.of(2026, 10, 3, 20, 30),
            end = LocalDateTime.of(2026, 10, 3, 22, 30),
            location = "Restaurante del hotel",
            description = "Menú especial de la asamblea familiar."
        )
    )

    suspend fun getAgenda(): List<AgendaItem> = items

    suspend fun getAgendaItem(id: String): AgendaItem? = items.find { it.id == id }
}