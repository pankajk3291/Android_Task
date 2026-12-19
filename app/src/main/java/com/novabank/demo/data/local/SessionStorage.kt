package com.novabank.demo.data.local

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

/** Remembers only a "logged in" flag. No password is ever stored. */
interface SessionStorage {
    fun isLoggedIn(): Boolean
    fun setLoggedIn(value: Boolean)
}

class SharedPrefsSessionStorage @Inject constructor(
    @ApplicationContext context: Context
) : SessionStorage {

    private val prefs = context.getSharedPreferences("session", Context.MODE_PRIVATE)

    override fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_LOGGED_IN, false)

    override fun setLoggedIn(value: Boolean) {
        prefs.edit().putBoolean(KEY_LOGGED_IN, value).apply()
    }

    private companion object {
        const val KEY_LOGGED_IN = "logged_in"
    }
}
