package com.novabank.demo.di

import javax.inject.Qualifier

/** Marks the CoroutineDispatcher used for background (IO) work, so tests can swap it. */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class IoDispatcher
