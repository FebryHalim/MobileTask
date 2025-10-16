package com.example.mobiletask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavGraph
import com.example.mobiletask.repository.AuthRepository
import com.example.mobiletask.repository.PokemonRepository
import com.example.mobiletask.ui.PokeMobileTheme
import com.example.mobiletask.viewmodel.AuthViewModel
import com.example.mobiletask.viewmodel.PokemonViewModel

class MainActivity : ComponentActivity() {

    // create repos and vms manually for simplicity
    private lateinit var authViewModel: AuthViewModel
    private lateinit var pokemonViewModel: PokemonViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val authRepo = AuthRepository(applicationContext)
        val pokeRepo = PokemonRepository(applicationContext)
        authViewModel = AuthViewModel(authRepo)
        pokemonViewModel = PokemonViewModel(pokeRepo)

        setContent {
            PokeMobileTheme {
                NavGraph(authViewModel = authViewModel, pokemonViewModel = pokemonViewModel)
            }
        }
    }
}
