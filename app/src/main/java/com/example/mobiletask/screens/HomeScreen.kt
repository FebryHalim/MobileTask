package com.example.mobiletask.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobiletask.viewmodel.PokemonViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(pokemonViewModel: PokemonViewModel, onOpenDetail: (String) -> Unit) {
    val pokemons by pokemonViewModel.pokemons.collectAsState()
    val loading by pokemonViewModel.loading.collectAsState()

    var query by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        if (pokemons.isEmpty()) pokemonViewModel.loadNext()
    }

    Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    label = { Text("Search by name") },
                    modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { if (query.isNotBlank()) onOpenDetail(query.trim().lowercase()) }) {
                Text("Search")
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        val listState = rememberLazyListState()
        LazyColumn(state = listState, modifier = Modifier.fillMaxSize()) {
            itemsIndexed(pokemons) { index, name ->
                Card(modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp)
                        .clickable { onOpenDetail(name) }
                ) {
                    Text(text = name.capitalize(), modifier = Modifier.padding(16.dp))
                }
                // load next when near end
                if (index == pokemons.lastIndex && !loading) {
                    LaunchedEffect(key1 = Unit) {
                        pokemonViewModel.loadNext()
                    }
                }
            }
            item {
                if (loading) {
                    Box(modifier = Modifier.fillMaxWidth().padding(16.dp), contentAlignment = androidx.compose.ui.Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
            }
        }
    }
}
