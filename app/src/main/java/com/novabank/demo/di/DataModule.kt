package com.novabank.demo.di

import com.novabank.demo.data.local.AccountsDataSource
import com.novabank.demo.data.local.AssetAccountsDataSource
import com.novabank.demo.data.local.SessionStorage
import com.novabank.demo.data.local.SharedPrefsSessionStorage
import com.novabank.demo.data.repository.CustomerRepositoryImpl
import com.novabank.demo.data.repository.MockAuthRepository
import com.novabank.demo.domain.repository.AuthRepository
import com.novabank.demo.domain.repository.CustomerRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/** Tells Hilt which implementation to use whenever an interface is requested. */
@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    abstract fun bindAuthRepository(impl: MockAuthRepository): AuthRepository

    @Binds
    abstract fun bindCustomerRepository(impl: CustomerRepositoryImpl): CustomerRepository

    @Binds
    abstract fun bindAccountsDataSource(impl: AssetAccountsDataSource): AccountsDataSource

    @Binds
    abstract fun bindSessionStorage(impl: SharedPrefsSessionStorage): SessionStorage
}
