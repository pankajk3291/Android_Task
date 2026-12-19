package com.novabank.demo.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.novabank.demo.R
import com.novabank.demo.domain.model.Account
import com.novabank.demo.domain.model.Customer
import com.novabank.demo.ui.common.CustomerDetails
import com.novabank.demo.ui.common.CustomerStateHost
import com.novabank.demo.ui.common.formatMoney
import com.novabank.demo.ui.common.labelRes
import com.novabank.demo.ui.customer.CustomerUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    state: CustomerUiState,
    onRetry: () -> Unit,
    onRefresh: () -> Unit
) {
    CustomerStateHost(state = state, onRetry = onRetry) { success ->
        PullToRefreshBox(
            isRefreshing = success.isRefreshing,
            onRefresh = onRefresh,
            modifier = Modifier.fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item { WelcomeCard(success.summary.customer) }
                item {
                    Text(
                        text = stringResource(R.string.home_accounts_title),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                items(success.summary.accounts, key = { it.id }) { account ->
                    AccountCard(account)
                }
            }
        }
    }
}

@Composable
private fun WelcomeCard(customer: Customer) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = stringResource(R.string.home_welcome, customer.name),
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(12.dp))
            CustomerDetails(customer)
        }
    }
}

@Composable
private fun AccountCard(account: Account) {
    val typeLabel = stringResource(account.type.labelRes())
    val balance = formatMoney(account.balance)
    // One clear sentence for screen readers instead of reading each piece separately
    val description = stringResource(R.string.account_description, typeLabel, account.last4, balance)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .semantics(mergeDescendants = true) { contentDescription = description }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = typeLabel, style = MaterialTheme.typography.titleMedium)
                Text(text = account.maskedNumber, style = MaterialTheme.typography.bodyMedium)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = balance,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = stringResource(R.string.account_available_balance),
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}
