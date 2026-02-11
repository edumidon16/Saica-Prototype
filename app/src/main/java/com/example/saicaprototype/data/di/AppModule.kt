package com.example.saicaprototype.data.di

import com.example.saicaprototype.data.repository.AgendaRepositoryImpl
import com.example.saicaprototype.domain.repository.AgendaRepository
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

}