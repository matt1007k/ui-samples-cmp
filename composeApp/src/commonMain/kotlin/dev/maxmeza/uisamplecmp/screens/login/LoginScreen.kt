package dev.maxmeza.uisamplecmp.screens.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun LoginScreen(navigateHome: () -> Unit) {
    Column(
        modifier = Modifier
            .safeContentPadding()
        ,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Welcome back!", style = MaterialTheme.typography.titleLarge)
        Button(onClick = navigateHome) {
            Text("Login In")
        }
    }
}