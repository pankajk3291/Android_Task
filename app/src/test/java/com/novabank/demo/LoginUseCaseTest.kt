package com.novabank.demo

import com.novabank.demo.data.repository.MockAuthRepository
import com.novabank.demo.domain.model.LoginResult
import com.novabank.demo.domain.usecase.LoginUseCase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class LoginUseCaseTest {

    private lateinit var session: FakeSessionStorage
    private lateinit var loginUseCase: LoginUseCase

    @Before
    fun setUp() {
        session = FakeSessionStorage()
        loginUseCase = LoginUseCase(MockAuthRepository(session))
    }

    @Test
    fun validCredentials_returnSuccess_andStartSession() {
        val result = loginUseCase("testuser", "Password123")

        assertEquals(LoginResult.Success, result)
        assertTrue(session.isLoggedIn())
    }

    @Test
    fun wrongPassword_returnsInvalidCredentials_andNoSession() {
        val result = loginUseCase("testuser", "wrong")

        assertEquals(LoginResult.InvalidCredentials, result)
        assertFalse(session.isLoggedIn())
    }

    @Test
    fun emptyFields_returnValidationErrorForBoth() {
        val result = loginUseCase("", "")

        assertEquals(LoginResult.ValidationError(usernameMissing = true, passwordMissing = true), result)
        assertFalse(session.isLoggedIn())
    }

    @Test
    fun blankUsername_onlyUsernameIsFlagged() {
        val result = loginUseCase("   ", "Password123")

        assertEquals(LoginResult.ValidationError(usernameMissing = true, passwordMissing = false), result)
    }
}
