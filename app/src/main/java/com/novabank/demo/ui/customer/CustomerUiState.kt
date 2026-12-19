package com.novabank.demo.ui.customer

import com.novabank.demo.domain.model.AppException
import com.novabank.demo.domain.model.CustomerSummary

sealed interface CustomerUiState {
    data object Loading : CustomerUiState
    data class Success(
        val summary: CustomerSummary,
        val isRefreshing: Boolean = false
    ) : CustomerUiState
    data class Error(val error: AppException) : CustomerUiState
}
