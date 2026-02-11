package com.example.saicaprototype.domain.model

import java.time.LocalDateTime

data class AgendaItem(
    val id: String,
    val title: String,
    val start: LocalDateTime,
    val end: LocalDateTime,
    val location: String,
    val description: String? = null
)