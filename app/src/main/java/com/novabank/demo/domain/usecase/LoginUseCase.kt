package com.novabank.demo.domain.usecase

import com.novabank.demo.domain.model.LoginResult
import com.novabank.demo.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(private val authRepository: AuthRepository) {

    operator fun invoke(username: String, password: String): LoginResult {
        val usernameMissing = username.isBlank()
        val passwordMissing = password.isEmpty()

        if (usernameMissing || passwordMissing) {
            return LoginResult.ValidationError(usernameMissing, passwordMissing)
        }

        return if (authRepository.login(username.trim(), password)) {
            LoginResult.Success
        } else {
            LoginResult.InvalidCredentials
        }
    }
}
