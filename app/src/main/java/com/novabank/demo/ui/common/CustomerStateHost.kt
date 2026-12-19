package com.novabank.demo.ui.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.novabank.demo.R
import com.novabank.demo.ui.customer.CustomerUiState

/**
 * Shows the loading spinner / error + retry / content for a CustomerUiState.
 * Home and Profile both use it, so the loading and error UI is written only once.
 */
@Composable
fun CustomerStateHost(
    state: CustomerUiState,
    onRetry: () -> Unit,
    content: @Composable (CustomerUiState.Success) -> Unit
) {
    when (state) {
        CustomerUiState.Loading -> {
            val loadingText = stringResource(R.string.loading)
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.semantics { contentDescription = loadingText }
                )
            }
        }

        is CustomerUiState.Error -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = state.error.userMessage(), textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = onRetry) { Text(stringResource(R.string.retry)) }
            }
        }

        is CustomerUiState.Success -> content(state)
    }
}
