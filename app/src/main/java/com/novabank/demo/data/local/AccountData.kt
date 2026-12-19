package com.novabank.demo.data.local

// Matches the structure of assets/accounts.json
data class AccountsResponse(val accounts: List<AccountDto>)

data class AccountDto(
    val id: String,
    val type: String,
    val last4: String,
    val balance: Double
)
