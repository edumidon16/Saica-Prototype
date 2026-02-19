package com.example.saicaprototype.domain.usecase

import com.example.saicaprototype.domain.model.WeatherItem
import com.example.saicaprototype.domain.repository.WeatherRepository
import javax.inject.Inject

class GetWeatherUseCase @Inject constructor(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(): List<WeatherItem>{
        return repository.getTiempo()
    }
}