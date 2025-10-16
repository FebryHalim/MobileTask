package com.example.mobiletask.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo

@Entity(tableName = "users")
data class UserEntity(
        @PrimaryKey(autoGenerate = true) val uid: Long = 0,
        @ColumnInfo val email: String,
        @ColumnInfo val password: String, // plain for demo; in prod hash it
        @ColumnInfo val name: String
)

@Entity(tableName = "pokemons")
data class PokemonEntity(
        @PrimaryKey val name: String,
        @ColumnInfo val cachedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "pokemon_details")
data class PokemonDetailEntity(
        @PrimaryKey val name: String,
        @ColumnInfo val abilities: String // comma separated
)
