package com.example.saicaprototype.data.local

import com.example.saicaprototype.domain.model.UserItem
import javax.inject.Inject

class FakeUsersDataSource @Inject constructor() {

    private val items = listOf(
        UserItem(
            id = "1",
            username = "Edu",
            password = "Edu"
        ),
        UserItem(
            id = "2",
            username = "E",
            password = "1"
        )
    )

    suspend fun getUsers(): List<UserItem>{
        return items
    }
}