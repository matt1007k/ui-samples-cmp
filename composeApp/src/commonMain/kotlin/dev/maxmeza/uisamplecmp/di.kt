package dev.maxmeza.uisamplecmp

import dev.maxmeza.uisamplecmp.navigation.AppRoutes
import dev.maxmeza.uisamplecmp.navigation.DefaultNavigator
import dev.maxmeza.uisamplecmp.navigation.Navigator
import dev.maxmeza.uisamplecmp.screens.detail.ProfileViewModel
import dev.maxmeza.uisamplecmp.screens.home.HomeViewModel
import dev.maxmeza.uisamplecmp.screens.login.LoginViewModel
import dev.maxmeza.uisamplecmp.screens.users.UsersViewModel
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(appModule, dataModule, domainModule, viewModelsModule)
    }
}

val appModule = module {
    single<Navigator> { DefaultNavigator(startDestination = AppRoutes.AuthGraph) }
}

val dataModule = module {

}

val domainModule = module {

}

val viewModelsModule = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::LoginViewModel)
    viewModelOf(::UsersViewModel)
    viewModelOf(::ProfileViewModel)
}