package com.novabank.demo

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

// Triggers Hilt code generation and creates the app-level dependency container
@HiltAndroidApp
class NovaBankApp : Application()
