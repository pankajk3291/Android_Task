package com.novabank.demo.domain.model

data class CustomerSummary(
    val customer: Customer,
    val accounts: List<Account>
)
