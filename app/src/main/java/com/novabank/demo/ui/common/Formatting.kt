package com.novabank.demo.ui.common

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.novabank.demo.R
import com.novabank.demo.domain.model.AccountType
import com.novabank.demo.domain.model.AppException
import java.text.NumberFormat
import java.util.Locale

fun formatMoney(amount: Double): String =
    NumberFormat.getCurrencyInstance(Locale.UK).format(amount) // e.g. £5,250.00

@StringRes
fun AccountType.labelRes(): Int = when (this) {
    AccountType.CURRENT -> R.string.account_type_current
    AccountType.SAVINGS -> R.string.account_type_savings
    AccountType.CREDIT_CARD -> R.string.account_type_credit_card
}

@Composable
fun AppException.userMessage(): String = when (this) {
    AppException.NoConnection -> stringResource(R.string.error_no_connection)
    is AppException.Server -> stringResource(R.string.error_server, code)
    AppException.EmptyResponse -> stringResource(R.string.error_empty)
    AppException.Unknown -> stringResource(R.string.error_unknown)
}
