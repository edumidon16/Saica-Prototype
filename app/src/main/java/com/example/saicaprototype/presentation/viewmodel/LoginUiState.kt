package com.example.saicaprototype.presentation.viewmodel

import com.example.saicaprototype.domain.model.UserItem

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    // val items: List<UserItem> = emptyList(), capaz que despues se utiliza
    val errorMessage: String? = null,
    val isLoggedIn: Boolean = false
)