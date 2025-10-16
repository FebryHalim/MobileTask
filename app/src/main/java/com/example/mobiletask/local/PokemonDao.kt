package com.example.mobiletask.local

import androidx.room.*

@Dao
interface PokemonDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(list: List<PokemonEntity>)

    @Query("SELECT * FROM pokemons ORDER BY cachedAt DESC LIMIT :limit OFFSET :offset")
    suspend fun load(limit: Int, offset: Int): List<PokemonEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDetail(detail: PokemonDetailEntity)

    @Query("SELECT * FROM pokemon_details WHERE name = :name LIMIT 1")
    suspend fun getDetail(name: String): PokemonDetailEntity?
}
