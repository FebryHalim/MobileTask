package com.example.mobiletask.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobiletask.viewmodel.PokemonViewModel

@Composable
fun DetailScreen(name: String, pokemonViewModel: PokemonViewModel, onBack: () -> Unit) {
    val detail by pokemonViewModel.detail.collectAsState()
    LaunchedEffect(name) {
        pokemonViewModel.loadDetail(name)
    }
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text(text = name.capitalize(), style = MaterialTheme.typography.h5)
            Button(onClick = onBack) { Text("Back") }
        }
        Spacer(modifier = Modifier.height(12.dp))
        if (detail != null) {
            Text("Abilities:", style = MaterialTheme.typography.subtitle1)
            Spacer(modifier = Modifier.height(8.dp))
            detail!!.second.forEach { ability ->
                Text("- ${ability.capitalize()}")
            }
        } else {
            Text("Loading or not available offline")
        }
    }
}
