package com.novabank.demo.domain.model

// The data layer converts library errors (IOException, HttpException...) into these,
// so the UI never needs to know about Retrofit.
sealed class AppException : Exception() {
    object NoConnection : AppException()
    data class Server(val code: Int) : AppException()
    object EmptyResponse : AppException()
    object Unknown : AppException()
}
