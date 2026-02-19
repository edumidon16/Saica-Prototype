package com.example.saicaprototype.domain.usecase

import com.example.saicaprototype.domain.model.UserItem
import com.example.saicaprototype.domain.repository.UserRepository
import javax.inject.Inject

class GetUserUseCase @Inject constructor(
    private val repository: UserRepository
) {

    suspend operator fun invoke(): List<UserItem>{
        return repository.getUsers()
    }
}