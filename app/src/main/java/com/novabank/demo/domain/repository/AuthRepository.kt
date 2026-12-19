package com.novabank.demo.domain.repository

interface AuthRepository {
    /** Returns true if the credentials are correct and starts a mock session. */
    fun login(username: String, password: String): Boolean
    fun logout()
    fun isLoggedIn(): Boolean
}
