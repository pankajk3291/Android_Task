package com.novabank.demo

import com.novabank.demo.data.local.AccountDto
import com.novabank.demo.data.local.AccountsDataSource
import com.novabank.demo.data.local.SessionStorage
import com.novabank.demo.domain.model.Account
import com.novabank.demo.domain.model.AccountType
import com.novabank.demo.domain.model.Customer
import com.novabank.demo.domain.model.CustomerSummary
import com.novabank.demo.domain.repository.CustomerRepository

/** Small hand written fakes used by the tests (no Android classes needed). */

class FakeSessionStorage : SessionStorage {
    private var _loggedIn = false
    override fun isLoggedIn() = _loggedIn
    override fun setLoggedIn(value: Boolean) {
        _loggedIn = value
    }
}

class FakeAccountsDataSource(
    private val accounts: List<AccountDto> = listOf(
        AccountDto("acc_001", "CURRENT", "1234", 5250.0),
        AccountDto("acc_002", "SAVINGS", "5678", 12750.0)
    )
) : AccountsDataSource {
    override fun getAccounts() = accounts
}

class FakeCustomerRepository : CustomerRepository {
    var result: Result<CustomerSummary> = Result.success(sampleSummary())
    override suspend fun getCustomerSummary() = result
}

fun sampleSummary() = CustomerSummary(
    customer = Customer(1, "Leanne Graham", "Bret", "Sincere@april.biz"),
    accounts = listOf(Account("acc_001", AccountType.CURRENT, "1234", 5250.0))
)
