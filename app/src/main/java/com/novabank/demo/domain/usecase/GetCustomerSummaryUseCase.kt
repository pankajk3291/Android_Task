package com.novabank.demo.domain.usecase

import com.novabank.demo.domain.model.CustomerSummary
import com.novabank.demo.domain.repository.CustomerRepository
import javax.inject.Inject

class GetCustomerSummaryUseCase @Inject constructor(private val repository: CustomerRepository) {
    suspend operator fun invoke(): Result<CustomerSummary> = repository.getCustomerSummary()
}
