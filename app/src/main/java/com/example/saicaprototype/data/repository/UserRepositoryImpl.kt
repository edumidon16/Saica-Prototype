package com.example.saicaprototype.data.repository

import com.example.saicaprototype.data.local.FakeUsersDataSource
import com.example.saicaprototype.domain.model.UserItem
import com.example.saicaprototype.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val dataSource: FakeUsersDataSource
): UserRepository {

    override suspend fun getUsers(): List<UserItem>{
        return dataSource.getUsers()
    }
}