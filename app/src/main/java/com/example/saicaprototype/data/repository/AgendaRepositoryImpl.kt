package com.example.saicaprototype.data.repository

import com.example.saicaprototype.data.local.FakeAgendaDataSource
import com.example.saicaprototype.domain.model.AgendaItem
import com.example.saicaprototype.domain.repository.AgendaRepository
import javax.inject.Inject

class AgendaRepositoryImpl @Inject constructor(
    private val dataSource: FakeAgendaDataSource
) : AgendaRepository{

    override suspend fun getAgenda(): List<AgendaItem>{
        return dataSource.getAgenda()
    }

    override suspend fun  getAgendaItem(id: String): AgendaItem? {
        return dataSource.getAgendaItem(id)
    }
}