package com.novabank.demo.ui.customer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.novabank.demo.domain.model.AppException
import com.novabank.demo.domain.usecase.GetCustomerSummaryUseCase
import com.novabank.demo.domain.usecase.LogoutUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * One ViewModel shared by the Home and Profile tabs (it lives in MainScreen).
 * Because of that, switching tabs does not trigger a new API call.
 */
@HiltViewModel
class CustomerViewModel @Inject constructor(
    private val getCustomerSummary: GetCustomerSummaryUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<CustomerUiState>(CustomerUiState.Loading)
    val uiState: StateFlow<CustomerUiState> = _uiState.asStateFlow()

    init {
        loadSummary()
    }

    /** Called from the error screen. */
    fun retry() {
        if (_uiState.value is CustomerUiState.Error) {
            _uiState.value = CustomerUiState.Loading
            loadSummary()
        }
    }

    /** Called by pull to refresh. Keeps the old data on screen while loading. */
    fun refresh() {
        val current = _uiState.value
        if (current is CustomerUiState.Success && !current.isRefreshing) {
            _uiState.value = current.copy(isRefreshing = true)
            loadSummary()
        }
    }

    fun logout() = logoutUseCase()

    private fun loadSummary() {
        viewModelScope.launch {
            getCustomerSummary().fold(
                onSuccess = { _uiState.value = CustomerUiState.Success(it) },
                onFailure = {
                    val error = it as? AppException ?: AppException.Unknown
                    _uiState.value = CustomerUiState.Error(error)
                }
            )
        }
    }
}
