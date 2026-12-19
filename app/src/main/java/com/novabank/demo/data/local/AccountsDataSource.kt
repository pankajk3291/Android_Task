package com.novabank.demo.data.local

interface AccountsDataSource {
    fun getAccounts(): List<AccountDto>
}
