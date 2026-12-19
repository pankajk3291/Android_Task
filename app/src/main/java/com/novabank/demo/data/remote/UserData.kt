package com.novabank.demo.data.remote

// JSONPlaceholder returns more fields (address, phone...). Gson ignores the ones we don't declare.
data class UserData(
    val id: Int,
    val name: String,
    val username: String,
    val email: String
)
