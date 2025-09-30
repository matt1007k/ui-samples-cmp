package dev.maxmeza.uisamplecmp.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.maxmeza.uisamplecmp.navigation.AppRoutes
import dev.maxmeza.uisamplecmp.navigation.Navigator
import kotlinx.coroutines.launch

class LoginViewModel(
    private val navigator: Navigator
): ViewModel() {

    fun login() {
        viewModelScope.launch {
            navigator.navigate(
                destination = AppRoutes.Home,
                navOptions = {
                    popUpTo(AppRoutes.AuthGraph) {
                        inclusive = true
                    }
                }
            )
        }
    }
}