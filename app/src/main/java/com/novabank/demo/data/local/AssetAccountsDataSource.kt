package com.novabank.demo.data.local

import android.content.Context
import com.google.gson.Gson
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

/** Reads the mock bank accounts from assets/accounts.json */
class AssetAccountsDataSource @Inject constructor(
    @ApplicationContext private val context: Context
) : AccountsDataSource {

    override fun getAccounts(): List<AccountDto> {
        context.assets.open(FILE_NAME).bufferedReader().use { reader ->
            return Gson().fromJson(reader, AccountsResponse::class.java).accounts
        }
    }

    private companion object {
        const val FILE_NAME = "accounts.json"
    }
}
