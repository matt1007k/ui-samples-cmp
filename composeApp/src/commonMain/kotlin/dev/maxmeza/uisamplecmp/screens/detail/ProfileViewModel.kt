package dev.maxmeza.uisamplecmp.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.maxmeza.uisamplecmp.navigation.Navigator
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val navigator: Navigator
) : ViewModel() {

    fun goBack() {
        viewModelScope.launch {
            navigator.navigateUp()
        }
    }
}