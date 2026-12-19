package com.novabank.demo.domain.model

enum class AccountType { CURRENT, SAVINGS, CREDIT_CARD }

data class Account(
    val id: String,
    val type: AccountType,
    val last4: String,
    val balance: Double
) {
    // Only the last 4 digits are ever stored, so the full number can't leak
    val maskedNumber: String
        get() = "**** $last4"
}
