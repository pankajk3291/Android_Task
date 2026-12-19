package com.novabank.demo.data.repository

import com.novabank.demo.data.local.SessionStorage
import com.novabank.demo.domain.repository.AuthRepository
import javax.inject.Inject
import javax.inject.Singleton

/** Fake authentication, there is no real backend for login in this demo. */
@Singleton
class MockAuthRepository @Inject constructor(
    private val sessionStorage: SessionStorage
) : AuthRepository {

    override fun login(username: String, password: String): Boolean {
        val valid = username == MOCK_USERNAME && password == MOCK_PASSWORD
        if (valid) sessionStorage.setLoggedIn(true)
        return valid
    }

    override fun logout() = sessionStorage.setLoggedIn(false)

    override fun isLoggedIn(): Boolean = sessionStorage.isLoggedIn()

    companion object {
        const val MOCK_USERNAME = "testuser"
        const val MOCK_PASSWORD = "Password123"
    }
}
