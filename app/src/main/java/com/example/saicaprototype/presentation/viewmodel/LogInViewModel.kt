package com.example.saicaprototype.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.saicaprototype.domain.usecase.GetUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class LogInViewModel @Inject constructor(
    private val getUserUseCase: GetUserUseCase
) : ViewModel() {

    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()
    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()
    private val _isLoginEnabled = MutableStateFlow(false)
    val isLoginEnabled = _isLoginEnabled.asStateFlow()
    fun onEmailChanged(userEmail: String) {
        _email.value = userEmail
    }

    fun onPasswordChanged(userPassword: String) {
        _password.value = userPassword
    }

    private fun validateLogin() {
        _isLoginEnabled.value =
            _email.value.isNotBlank() && _password.value.isNotBlank()
    }


}