package com.app.bhangarwale

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import org.koin.compose.KoinApplication
import org.koin.plugin.module.dsl.koinConfiguration

@Composable
@Preview
fun App(onNavHostReady: suspend (NavController) -> Unit = {}) {
    KoinApplication(configuration = koinConfiguration<KoinApp>()) {
        val navController = rememberNavController()
        var request by remember { mutableStateOf<Request?>(null) }
        // Marathi by default; "en", "hi" or "mr" after the admin picks one
        var appLocale by remember { mutableStateOf<String?>("mr") }
        AppEnvironment(appLocale) {
            NavHost(navController, "splash") {
                composable("splash") {
                    Splash(onFinished = {
                        // Later: check login here and choose "home" or "login"
                        navController.navigate("login") {
                            popUpTo("splash") {
                                inclusive = true
                            }
                        }
                    })
                }
                composable("login") {
                    Login(onLoginSuccess = {
                        navController.navigate(
                            "home"
                        ) {
                            popUpTo("login") {
                                inclusive = true
                            }
                        }
                    }, onLanguageChange = { appLocale = it })
                }
                composable("home") {
                    Home(onOpenRequestPage={ requestDetail ->
                        request = requestDetail
                        navController.navigate("requestDetails")
                    }, onLanguageChange = { appLocale = it })
                }
                composable("requestDetails") {
                    RequestDetails(request = request as Request){
                        navController.popBackStack()
                    }
                }
            }
        }
        LaunchedEffect(navController) {
            onNavHostReady(navController)
        }
    }
}