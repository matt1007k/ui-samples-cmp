package dev.maxmeza.uisamplecmp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import dev.maxmeza.uisamplecmp.screens.detail.ProfileViewModel
import dev.maxmeza.uisamplecmp.screens.detail.UserProfileScreen
import dev.maxmeza.uisamplecmp.screens.home.HomeScreen
import dev.maxmeza.uisamplecmp.screens.home.HomeViewModel
import dev.maxmeza.uisamplecmp.screens.login.LoginScreen
import dev.maxmeza.uisamplecmp.screens.login.LoginViewModel
import dev.maxmeza.uisamplecmp.screens.users.UsersListScreen
import dev.maxmeza.uisamplecmp.screens.users.UsersViewModel
import dev.maxmeza.uisamplecmp.util.ObserveAsEvents
import org.koin.compose.koinInject

@Composable
fun AppNavHost(navController: NavHostController) {
    val navigator = koinInject<Navigator>()

    ObserveAsEvents(flow = navigator.navigationActions) { action ->
        when(action) {
            is NavigationAction.Navigate -> navController.navigate(route = action.destination) {
                action.navOptions(this)
            }
            NavigationAction.NavigationUp -> navController.navigateUp()
        }
    }

    NavHost(
        navController = navController,
        startDestination = navigator.startDestination
    ) {
        navigation<AppRoutes.AuthGraph>(startDestination = AppRoutes.Login) {
            composable<AppRoutes.Login> {
                val viewModel = koinInject<LoginViewModel>()
                LoginScreen(
                    navigateHome = viewModel::login
                )
            }
        }
        navigation<AppRoutes.HomeGraph>(startDestination = AppRoutes.Home) {
            composable<AppRoutes.Home> {
                val viewModel = koinInject<HomeViewModel>()
                HomeScreen(
                    onNavigateToUsers = viewModel::navigateToUserList
                )
            }

            composable<AppRoutes.UsersList> {
                val viewModel = koinInject<UsersViewModel>()
                UsersListScreen(
                    onNavigateToHome = {
                        navController.navigate(AppRoutes.Home)
                    },
                    onNavigateToUserProfile = { userId ->
                        viewModel.navigateToProfile(userId)
                    }
                )
            }

            composable<AppRoutes.UserProfile> { backStackEntry ->
                val viewModel = koinInject<ProfileViewModel>()
                val userProfile = backStackEntry.toRoute<AppRoutes.UserProfile>()
                UserProfileScreen(userProfile.userId, onNavigateToUsersList = viewModel::goBack)
            }
        }
    }
}