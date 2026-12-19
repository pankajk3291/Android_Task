package com.novabank.demo.data.remote

import retrofit2.http.GET

interface UsersApi {
    @GET("users")
    suspend fun getUsers(): List<UserData>
}
