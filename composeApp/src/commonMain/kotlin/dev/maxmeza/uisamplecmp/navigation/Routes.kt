package dev.maxmeza.uisamplecmp.navigation

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
sealed class AppRoutes {
    @Serializable
    @SerialName("auth")
    object AuthGraph: AppRoutes()

    @Serializable
    @SerialName("admin")
    object HomeGraph: AppRoutes()

    @Serializable
    @SerialName("login")
    object Login : AppRoutes()

    @Serializable
    @SerialName("home")
    object Home : AppRoutes()

    @Serializable
    @SerialName("users")
    object UsersList : AppRoutes()

    @Serializable
    @SerialName("profile") // This creates a URL like /#profile/123
    data class UserProfile(val userId: String) : AppRoutes()
}