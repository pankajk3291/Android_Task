package com.novabank.demo.data.repository

import com.novabank.demo.data.local.AccountsDataSource
import com.novabank.demo.di.IoDispatcher
import com.novabank.demo.data.mapper.toDomain
import com.novabank.demo.data.remote.UsersApi
import com.novabank.demo.domain.model.AppException
import com.novabank.demo.domain.model.CustomerSummary
import com.novabank.demo.domain.repository.CustomerRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

/**
 * Customer comes from the public Users API (first user = logged in customer).
 * Accounts are mocked and come from assets/accounts.json.
 */
class CustomerRepositoryImpl @Inject constructor(
    private val usersApi: UsersApi,
    private val accountsDataSource: AccountsDataSource,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : CustomerRepository {

    override suspend fun getCustomerSummary(): Result<CustomerSummary> = withContext(ioDispatcher) {
        try {
            val user = usersApi.getUsers().firstOrNull() ?: throw AppException.EmptyResponse
            val accounts = accountsDataSource.getAccounts().mapNotNull { it.toDomain() }
            Result.success(CustomerSummary(customer = user.toDomain(), accounts = accounts))
        } catch (e: CancellationException) {
            throw e // never swallow cancellation
        } catch (e: AppException) {
            Result.failure<CustomerSummary>(e)
        } catch (e: IOException) {
            Result.failure<CustomerSummary>(AppException.NoConnection)
        } catch (e: HttpException) {
            Result.failure<CustomerSummary>(AppException.Server(e.code()))
        } catch (e: Exception) {
            Result.failure<CustomerSummary>(AppException.Unknown)
        }
    }
}
