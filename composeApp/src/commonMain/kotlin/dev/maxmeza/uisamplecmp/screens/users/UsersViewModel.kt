package dev.maxmeza.uisamplecmp.screens.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.maxmeza.uisamplecmp.navigation.AppRoutes
import dev.maxmeza.uisamplecmp.navigation.Navigator
import kotlinx.coroutines.launch

class UsersViewModel(
    private val navigator: Navigator
): ViewModel() {

    fun navigateToProfile(userId: String) {
        viewModelScope.launch {
            navigator.navigate(
                destination = AppRoutes.UserProfile(userId)
            )
        }
    }
}