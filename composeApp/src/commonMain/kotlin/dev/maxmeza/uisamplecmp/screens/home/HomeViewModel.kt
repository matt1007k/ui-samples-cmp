package dev.maxmeza.uisamplecmp.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.maxmeza.uisamplecmp.navigation.AppRoutes
import dev.maxmeza.uisamplecmp.navigation.Navigator
import kotlinx.coroutines.launch

class HomeViewModel(
    private val navigator: Navigator
): ViewModel() {

    fun navigateToUserList() {
        viewModelScope.launch {
            navigator.navigate(
                destination = AppRoutes.UsersList
            )
        }
    }
}