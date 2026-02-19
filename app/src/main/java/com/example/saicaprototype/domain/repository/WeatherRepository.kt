package com.example.saicaprototype.domain.repository

import com.example.saicaprototype.domain.model.WeatherItem


interface WeatherRepository {

    suspend fun getTiempo(): List<WeatherItem>

}