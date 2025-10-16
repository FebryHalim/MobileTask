package com.example.mobiletask.repository

import android.content.Context
import android.util.Log
import com.example.mobiletask.api.RetrofitClient
import com.example.mobiletask.local.AppDatabase
import com.example.mobiletask.local.PokemonDetailEntity
import com.example.mobiletask.local.PokemonEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PokemonRepository(private val context: Context) {
    private val api = RetrofitClient.create()
    private val db = AppDatabase.get(context)
    private val pokemonDao = db.pokemonDao()

    suspend fun fetchPokemons(limit: Int, offset: Int): List<String> {
        return withContext(Dispatchers.IO) {
            try {
                Log.d("PokemonRepo", "Fetching pokemons offset=$offset limit=$limit")
                val res = api.getPokemons(limit, offset)
                val names = res.results.map { it.name }
                Log.d("PokemonRepo", "Fetched ${names.size} pokemons: $names")
                // cache to db
                pokemonDao.insertAll(names.map { PokemonEntity(it) })
                names
            } catch (e: Exception) {
                Log.e("PokemonRepo", "Error fetching pokemons", e)
                // offline or error -> return from DB
                val cached = pokemonDao.load(limit, offset).map { it.name }
                Log.d("PokemonRepo", "Using cached: $cached")
                cached
            }
        }
    }


    suspend fun getPokemonDetail(name: String): Pair<String, List<String>> {
        return withContext(Dispatchers.IO) {
            try {
                val dto = api.getPokemonDetail(name)
                val abilities = dto.abilities.map { it.ability.name }
                // cache
                pokemonDao.insertDetail(PokemonDetailEntity(name, abilities.joinToString(",")))
                Pair(dto.name, abilities)
            } catch (e: Exception) {
                val cached = pokemonDao.getDetail(name)
                if (cached != null) {
                    Pair(cached.name, cached.abilities.split(",").filter { it.isNotBlank() })
                } else {
                    throw e
                }
            }
        }
    }
}
