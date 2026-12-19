package com.novabank.demo.ui.login

import androidx.lifecycle.ViewModel
import com.novabank.demo.domain.model.LoginResult
import com.novabank.demo.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onUsernameChange(value: String) {
        _uiState.update {
            it.copy(username = value, usernameMissing = false, invalidCredentials = false)
        }
    }

    fun onPasswordChange(value: String) {
        _uiState.update {
            it.copy(password = value, passwordMissing = false, invalidCredentials = false)
        }
    }

    fun onLoginClick() {
        val state = _uiState.value
        when (val result = loginUseCase(state.username, state.password)) {
            LoginResult.Success -> _uiState.update { it.copy(loginSuccess = true) }
            is LoginResult.ValidationError -> _uiState.update {
                it.copy(
                    usernameMissing = result.usernameMissing,
                    passwordMissing = result.passwordMissing,
                    invalidCredentials = false
                )
            }
            LoginResult.InvalidCredentials -> _uiState.update { it.copy(invalidCredentials = true) }
        }
    }
}
