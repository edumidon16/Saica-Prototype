package com.example.saicaprototype.data.di

import com.example.saicaprototype.data.repository.AgendaRepositoryImpl
import com.example.saicaprototype.data.repository.UserRepositoryImpl
import com.example.saicaprototype.data.repository.WeatherRepositoryImpl
import com.example.saicaprototype.domain.repository.AgendaRepository
import com.example.saicaprototype.domain.repository.UserRepository
import com.example.saicaprototype.domain.repository.WeatherRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindAgendaRepository(
        impl: AgendaRepositoryImpl
    ): AgendaRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(
        impl: UserRepositoryImpl
    ): UserRepository

    @Binds
    @Singleton
    abstract fun bindWeatherRepository(
        impl: WeatherRepositoryImpl
    ): WeatherRepository




}