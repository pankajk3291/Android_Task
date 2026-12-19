package com.novabank.demo.data.mapper

import com.novabank.demo.data.local.AccountDto
import com.novabank.demo.data.remote.UserData
import com.novabank.demo.domain.model.Account
import com.novabank.demo.domain.model.AccountType
import com.novabank.demo.domain.model.Customer

fun UserData.toDomain() = Customer(id = id, name = name, username = username, email = email)

/** Returns null for an unknown account type so one bad row doesn't break the whole screen. */
fun AccountDto.toDomain(): Account? {
    val accountType = AccountType.entries.firstOrNull { it.name == type } ?: return null
    return Account(id = id, type = accountType, last4 = last4, balance = balance)
}
