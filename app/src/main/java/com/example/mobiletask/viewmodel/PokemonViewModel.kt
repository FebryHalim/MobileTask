package com.example.mobiletask.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobiletask.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PokemonViewModel(private val repo: PokemonRepository) : ViewModel() {

    private val _pokemons = MutableStateFlow<List<String>>(emptyList())
    val pokemons: StateFlow<List<String>> = _pokemons

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _detail = MutableStateFlow<Pair<String, List<String>>?>(null)
    val detail: StateFlow<Pair<String, List<String>>?> = _detail

    private var currentOffset = 0
    private val pageSize = 10

    fun loadNext() {
        if (_loading.value) return
        viewModelScope.launch {
            _loading.value = true
            val list = repo.fetchPokemons(pageSize, currentOffset)
            currentOffset += list.size
            _pokemons.value = _pokemons.value + list
            _loading.value = false
        }
    }

    fun refresh() {
        currentOffset = 0
        _pokemons.value = emptyList()
        loadNext()
    }

    fun loadDetail(name: String) {
        viewModelScope.launch {
            try {
                val d = repo.getPokemonDetail(name)
                _detail.value = d
            } catch (_: Exception) {
                _detail.value = null
            }
        }
    }
}
