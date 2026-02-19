package com.example.saicaprototype.domain.repository

import com.example.saicaprototype.domain.model.UserItem

interface UserRepository {

    suspend fun getUsers(): List<UserItem>
}