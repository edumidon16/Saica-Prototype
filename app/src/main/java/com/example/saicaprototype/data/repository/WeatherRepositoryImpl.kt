package com.example.saicaprototype.data.repository

import com.example.saicaprototype.data.local.FakeWeatherDataScource
import com.example.saicaprototype.domain.model.WeatherItem
import com.example.saicaprototype.domain.repository.WeatherRepository
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val dataScource: FakeWeatherDataScource
): WeatherRepository {
    override suspend fun getTiempo(): List<WeatherItem> {
        return dataScource.getTiempo()
    }
}