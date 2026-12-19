package com.novabank.demo.domain.repository

import com.novabank.demo.domain.model.CustomerSummary

interface CustomerRepository {
    suspend fun getCustomerSummary(): Result<CustomerSummary>
}
