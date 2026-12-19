package com.novabank.demo.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.novabank.demo.R

enum class BottomTab(
    val route: String,
    @param:StringRes val labelRes: Int,
    val icon: ImageVector
) {
    HOME("home", R.string.tab_home, Icons.Filled.Home),
    PAYMENTS("payments", R.string.tab_payments, Icons.Filled.Payment),
    CARDS("cards", R.string.tab_cards, Icons.Filled.CreditCard),
    PROFILE("profile", R.string.tab_profile, Icons.Filled.Person)
}
