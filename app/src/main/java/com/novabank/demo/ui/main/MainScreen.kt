package com.novabank.demo.ui.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.novabank.demo.R
import com.novabank.demo.ui.customer.CustomerViewModel
import com.novabank.demo.ui.home.HomeScreen
import com.novabank.demo.ui.navigation.BottomTab
import com.novabank.demo.ui.placeholder.PlaceholderScreen
import com.novabank.demo.ui.profile.ProfileScreen

/**
 * Screen shown after login: bottom navigation + 4 tabs.
 * The CustomerViewModel is created here (not inside each tab) so Home and Profile
 * share the same data and the API is only called once.
 */
@Composable
fun MainScreen(onLoggedOut: () -> Unit) {
    val customerViewModel: CustomerViewModel = hiltViewModel()
    val customerState by customerViewModel.uiState.collectAsStateWithLifecycle()

    val tabNavController = rememberNavController()
    val backStackEntry by tabNavController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                BottomTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = currentRoute == tab.route,
                        onClick = {
                            tabNavController.navigate(tab.route) {
                                // Keep one copy of each tab and remember its state
                                popUpTo(tabNavController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(imageVector = tab.icon, contentDescription = null) },
                        label = { Text(stringResource(tab.labelRes)) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = tabNavController,
            startDestination = BottomTab.HOME.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomTab.HOME.route) {
                HomeScreen(
                    state = customerState,
                    onRetry = customerViewModel::retry,
                    onRefresh = customerViewModel::refresh
                )
            }
            composable(BottomTab.PAYMENTS.route) {
                PlaceholderScreen(stringResource(R.string.payments_placeholder))
            }
            composable(BottomTab.CARDS.route) {
                PlaceholderScreen(stringResource(R.string.cards_placeholder))
            }
            composable(BottomTab.PROFILE.route) {
                ProfileScreen(
                    state = customerState,
                    onRetry = customerViewModel::retry,
                    onLogout = {
                        customerViewModel.logout()
                        onLoggedOut()
                    }
                )
            }
        }
    }
}
