package com.novabank.demo.domain.model

sealed interface LoginResult {
    data object Success : LoginResult
    data class ValidationError(
        val usernameMissing: Boolean,
        val passwordMissing: Boolean
    ) : LoginResult
    data object InvalidCredentials : LoginResult
}
