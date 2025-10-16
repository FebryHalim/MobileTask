package com.example.mobiletask.screens

import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobiletask.viewmodel.AuthViewModel
import com.example.mobiletask.viewmodel.PokemonViewModel

@Composable
fun MainScreen(authViewModel: AuthViewModel, pokemonViewModel: PokemonViewModel, onOpenDetail: (String) -> Unit) {
    val tabs = listOf("Home", "Profile")
    var selected by remember { mutableStateOf(0) }

    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = selected) {
            tabs.forEachIndexed { idx, title ->
                Tab(selected = selected==idx, onClick = { selected = idx }, text = { Text(title) })
            }
        }
        when (selected) {
            0 -> HomeScreen(pokemonViewModel = pokemonViewModel, onOpenDetail = onOpenDetail)
            1 -> ProfileScreen(authViewModel = authViewModel)
        }
    }
}
