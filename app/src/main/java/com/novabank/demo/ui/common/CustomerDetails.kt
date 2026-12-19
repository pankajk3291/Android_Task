package com.novabank.demo.ui.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.novabank.demo.R
import com.novabank.demo.domain.model.Customer

/** Name, username and email. Used on the Home and Profile screens. */
@Composable
fun CustomerDetails(customer: Customer) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        InfoRow(stringResource(R.string.customer_name), customer.name)
        InfoRow(stringResource(R.string.customer_username), customer.username)
        InfoRow(stringResource(R.string.customer_email), customer.email)
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Column {
        Text(text = label, style = MaterialTheme.typography.labelMedium)
        Text(text = value, style = MaterialTheme.typography.bodyLarge)
    }
}
