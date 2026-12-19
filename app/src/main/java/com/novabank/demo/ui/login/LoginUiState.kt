package com.novabank.demo.ui.login

data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val usernameMissing: Boolean = false,
    val passwordMissing: Boolean = false,
    val invalidCredentials: Boolean = false,
    val loginSuccess: Boolean = false
)
