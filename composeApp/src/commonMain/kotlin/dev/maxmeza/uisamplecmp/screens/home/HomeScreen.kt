package dev.maxmeza.uisamplecmp.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.window.core.layout.WindowSizeClass
import dev.maxmeza.uisamplecmp.navigation.AppRoutes
import dev.maxmeza.uisamplecmp.util.DeviceConfiguration

@Composable
fun HomeScreen(onNavigateToUsers: () -> Unit) {
    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
    val deviceConfiguration = DeviceConfiguration.fromWindowSizeClass(windowSizeClass)
    val deviceConfiguration2 = DeviceConfiguration.fromWindowSizeClassNew(windowSizeClass)

    val widthClass = windowSizeClass.windowWidthSizeClass
    val heightClass = windowSizeClass.windowHeightSizeClass

    val isMediumPortrait = windowSizeClass.isHeightAtLeastBreakpoint(WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND)
    val isExpandedPortrait = windowSizeClass.isHeightAtLeastBreakpoint(WindowSizeClass.HEIGHT_DP_EXPANDED_LOWER_BOUND)

    val isWidthMediumLanscape = windowSizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)
    val isWidthExpandedLanscape = windowSizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND)
    val isWidthLargeLanscape = windowSizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_LARGE_LOWER_BOUND)
    val isWidthExtraLargeLanscape = windowSizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_EXTRA_LARGE_LOWER_BOUND)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeContentPadding()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(text = "deviceConfiguration2 $deviceConfiguration2", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "windowSizeClass ${windowSizeClass.toString()}", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "widthClass $widthClass", style = MaterialTheme.typography.titleLarge)
        Text(text = "heightClass $heightClass", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "HEIGHT_DP_MEDIUM_LOWER_BOUND $isMediumPortrait", style = MaterialTheme.typography.titleLarge)
        Text(text = "HEIGHT_DP_EXPANDED_LOWER_BOUND $isExpandedPortrait", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "WIDTH_DP_MEDIUM_LOWER_BOUND $isWidthMediumLanscape", style = MaterialTheme.typography.titleLarge)
        Text(text = "WIDTH_DP_EXPANDED_LOWER_BOUND $isWidthExpandedLanscape", style = MaterialTheme.typography.titleLarge)
        Text(text = "WIDTH_DP_LARGE_LOWER_BOUND $isWidthLargeLanscape", style = MaterialTheme.typography.titleLarge)
        Text(text = "WIDTH_DP_EXTRA_LARGE_LOWER_BOUND $isWidthExtraLargeLanscape", style = MaterialTheme.typography.titleLarge)

        when (deviceConfiguration) {
            DeviceConfiguration.MOBILE_PORTRAIT -> {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(30.dp)
                ) {
                    Text(text = "Home Screen", style = MaterialTheme.typography.titleLarge)
                    Button(onClick = {
                        onNavigateToUsers()
                    }) {
                        Text("Go to User List")
                    }
                }
            }
            DeviceConfiguration.MOBILE_LANDSCAPE -> {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(30.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Home Screen MOBILE_LANDSCAPE", style = MaterialTheme.typography.titleLarge)
                    Button(onClick = {
                        onNavigateToUsers()
                    }) {
                        Text("Go to User List")
                    }
                }
            }
            DeviceConfiguration.TABLET_PORTRAIT -> {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(30.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Home Screen TABLET_PORTRAIT", style = MaterialTheme.typography.titleLarge)
                    Button(onClick = {
                        onNavigateToUsers()
                    }) {
                        Text("Go to User List")
                    }
                }
            }
            DeviceConfiguration.TABLET_LANDSCAPE -> {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(30.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Home Screen TABLET_LANDSCAPE", style = MaterialTheme.typography.titleLarge)
                    Button(onClick = {
                        onNavigateToUsers()
                    }) {
                        Text("Go to User List")
                    }
                }
            }
            DeviceConfiguration.DESKTOP -> {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(30.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Home Screen Desktop", style = MaterialTheme.typography.titleLarge)
                    Button(onClick = {
                        onNavigateToUsers()
                    }) {
                        Text("Go to User List")
                    }
                }
            }
        }

        when (deviceConfiguration2) {
            DeviceConfiguration.MOBILE_PORTRAIT -> {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(30.dp)
                ) {
                    Text(text = "Home Screen MOBILE_PORTRAIT", style = MaterialTheme.typography.titleLarge)
                    Button(onClick = {
                        onNavigateToUsers()
                    }) {
                        Text("Go to User List")
                    }
                }
            }
            DeviceConfiguration.MOBILE_LANDSCAPE -> {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(30.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Home Screen MOBILE_LANDSCAPE", style = MaterialTheme.typography.titleLarge)
                    Button(onClick = {
                        onNavigateToUsers()
                    }) {
                        Text("Go to User List")
                    }
                }
            }
            DeviceConfiguration.TABLET_PORTRAIT -> {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(30.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Home Screen TABLET_PORTRAIT", style = MaterialTheme.typography.titleLarge)
                    Button(onClick = {
                        onNavigateToUsers()
                    }) {
                        Text("Go to User List")
                    }
                }
            }
            DeviceConfiguration.TABLET_LANDSCAPE -> {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(30.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Home Screen TABLET_LANDSCAPE", style = MaterialTheme.typography.titleLarge)
                    Button(onClick = {
                        onNavigateToUsers()
                    }) {
                        Text("Go to User List")
                    }
                }
            }
            DeviceConfiguration.DESKTOP -> {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(30.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Home Screen Desktop", style = MaterialTheme.typography.titleLarge)
                    Button(onClick = {
                        onNavigateToUsers()
                    }) {
                        Text("Go to User List")
                    }
                }
            }
        }
    }

}