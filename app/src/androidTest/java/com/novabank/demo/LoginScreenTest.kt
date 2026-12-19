package com.novabank.demo

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import com.novabank.demo.ui.login.LoginScreen
import com.novabank.demo.ui.login.LoginUiState
import com.novabank.demo.ui.theme.NovaBankTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun missingFields_showRequiredMessages() {
        composeRule.setContent {
            NovaBankTheme {
                LoginScreen(
                    state = LoginUiState(usernameMissing = true, passwordMissing = true),
                    onUsernameChange = {},
                    onPasswordChange = {},
                    onLoginClick = {}
                )
            }
        }

        composeRule.onNodeWithText(context.getString(R.string.error_username_required)).assertIsDisplayed()
        composeRule.onNodeWithText(context.getString(R.string.error_password_required)).assertIsDisplayed()
    }

    @Test
    fun loginButton_callsCallback() {
        var clicked = false
        composeRule.setContent {
            NovaBankTheme {
                LoginScreen(
                    state = LoginUiState(),
                    onUsernameChange = {},
                    onPasswordChange = {},
                    onLoginClick = { clicked = true }
                )
            }
        }

        composeRule.onNodeWithText(context.getString(R.string.login_button)).performClick()

        assertTrue(clicked)
    }
}
