package com.novabank.demo

import com.novabank.demo.data.remote.UserData
import com.novabank.demo.data.remote.UsersApi
import com.novabank.demo.data.repository.CustomerRepositoryImpl
import com.novabank.demo.domain.model.AccountType
import com.novabank.demo.domain.model.AppException
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class CustomerRepositoryImplTest {

    // The API is mocked with MockK, the accounts come from a fake data source
    private val api = mockk<UsersApi>()

    private fun createRepository(testScheduler: kotlinx.coroutines.test.TestCoroutineScheduler) =
        CustomerRepositoryImpl(api, FakeAccountsDataSource(), UnconfinedTestDispatcher(testScheduler))

    @Test
    fun success_usesFirstUser_andMapsAccounts() = runTest {
        coEvery { api.getUsers() } returns listOf(
            UserData(1, "Leanne Graham", "Bret", "Sincere@april.biz"),
            UserData(2, "Ervin Howell", "Antonette", "Shanna@melissa.tv")
        )

        val result = createRepository(testScheduler).getCustomerSummary()

        assertTrue(result.isSuccess)
        val summary = result.getOrThrow()
        assertEquals("Leanne Graham", summary.customer.name)
        assertEquals(2, summary.accounts.size)
        assertEquals(AccountType.CURRENT, summary.accounts[0].type)
        assertEquals("**** 1234", summary.accounts[0].maskedNumber)
    }

    @Test
    fun ioException_isMappedToNoConnection() = runTest {
        coEvery { api.getUsers() } throws IOException("offline")

        val result = createRepository(testScheduler).getCustomerSummary()

        assertEquals(AppException.NoConnection, result.exceptionOrNull())
    }

    @Test
    fun httpError_isMappedToServerError() = runTest {
        val errorResponse = Response.error<List<UserData>>(500, "".toResponseBody())
        coEvery { api.getUsers() } throws HttpException(errorResponse)

        val result = createRepository(testScheduler).getCustomerSummary()

        assertEquals(AppException.Server(500), result.exceptionOrNull())
    }

    @Test
    fun emptyUserList_isMappedToEmptyResponse() = runTest {
        coEvery { api.getUsers() } returns emptyList()

        val result = createRepository(testScheduler).getCustomerSummary()

        assertEquals(AppException.EmptyResponse, result.exceptionOrNull())
    }
}
