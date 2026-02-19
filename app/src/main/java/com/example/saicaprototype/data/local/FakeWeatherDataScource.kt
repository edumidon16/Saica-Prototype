package com.example.saicaprototype.data.local

import com.example.saicaprototype.domain.model.WeatherItem
import javax.inject.Inject

class FakeWeatherDataScource @Inject constructor (){

    private val items = listOf(
        WeatherItem(
            id = "1",
            lugar = "Logroño",
            dia = "Viernes",
            description = "Soleado"
        ),
        WeatherItem(
            id = "2",
            lugar = "Logroño",
            dia = "Sabado",
            description = "Nublado"
        )
    )

    suspend fun getTiempo(): List<WeatherItem> = items
}