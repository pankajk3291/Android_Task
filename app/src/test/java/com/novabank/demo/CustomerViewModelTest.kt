package com.novabank.demo

import com.novabank.demo.data.repository.MockAuthRepository
import com.novabank.demo.domain.model.AppException
import com.novabank.demo.domain.usecase.GetCustomerSummaryUseCase
import com.novabank.demo.domain.usecase.LogoutUseCase
import com.novabank.demo.ui.customer.CustomerUiState
import com.novabank.demo.ui.customer.CustomerViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CustomerViewModelTest {

    private val repository = FakeCustomerRepository()
    private val session = FakeSessionStorage()

    @Before
    fun setUp() {
        // viewModelScope uses Dispatchers.Main, which does not exist in plain unit tests
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun createViewModel() = CustomerViewModel(
        GetCustomerSummaryUseCase(repository),
        LogoutUseCase(MockAuthRepository(session))
    )

    @Test
    fun init_loadsCustomer_andShowsSuccess() {
        val viewModel = createViewModel()

        val state = viewModel.uiState.value
        assertTrue(state is CustomerUiState.Success)
        assertEquals("Leanne Graham", (state as CustomerUiState.Success).summary.customer.name)
    }

    @Test
    fun apiFailure_showsError_thenRetryRecovers() {
        repository.result = Result.failure(AppException.NoConnection)
        val viewModel = createViewModel()

        assertEquals(CustomerUiState.Error(AppException.NoConnection), viewModel.uiState.value)

        // network is back
        repository.result = Result.success(sampleSummary())
        viewModel.retry()

        assertTrue(viewModel.uiState.value is CustomerUiState.Success)
    }

    @Test
    fun logout_clearsSession() {
        session.setLoggedIn(true)
        val viewModel = createViewModel()

        viewModel.logout()

        assertFalse(session.isLoggedIn())
    }
}
