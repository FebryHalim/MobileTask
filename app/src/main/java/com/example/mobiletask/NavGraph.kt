package com.example.mobiletask

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.mobiletask.screens.DetailScreen
import com.example.mobiletask.screens.LoginScreen
import com.example.mobiletask.screens.MainScreen
import com.example.mobiletask.screens.RegisterScreen
import com.example.mobiletask.viewmodel.AuthViewModel
import com.example.mobiletask.viewmodel.PokemonViewModel

@Composable
fun NavGraph(authViewModel: AuthViewModel, pokemonViewModel: PokemonViewModel) {
    val nav = rememberNavController()
    NavHost(nav, startDestination = "login") {
        composable("login") {
            LoginScreen(
                    onRegister = { nav.navigate("register") },
                    onLoginSuccess = {
                        nav.navigate("main") {
                            popUpTo("login") { inclusive = true }
                        }
                    },
                    authViewModel = authViewModel
            )
        }
        composable("register") {
            RegisterScreen(onRegistered = { nav.popBackStack() }, authViewModel = authViewModel)
        }
        composable("main") {
            MainScreen(
                    authViewModel = authViewModel,
                    pokemonViewModel = pokemonViewModel,
                    onOpenDetail = { name -> nav.navigate("detail/$name") }
            )
        }
        composable(
                "detail/{name}",
                arguments = listOf(navArgument("name") { type = NavType.StringType })
        ) { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            DetailScreen(name = name, pokemonViewModel = pokemonViewModel, onBack = { nav.popBackStack() })
        }
    }
}
