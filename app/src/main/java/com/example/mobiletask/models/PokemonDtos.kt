package com.example.mobiletask.models

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

// response for list
@JsonClass(generateAdapter = true)
data class PokemonListResponse(
        val count: Int,
        val next: String?,
        val previous: String?,
        val results: List<PokemonListItemDto>
)

@JsonClass(generateAdapter = true)
data class PokemonListItemDto(
        val name: String,
        val url: String
)

// detail response
@JsonClass(generateAdapter = true)
data class PokemonDetailDto(
        val id: Int,
        val name: String,
        val abilities: List<AbilitySlot>
)

@JsonClass(generateAdapter = true)
data class AbilitySlot(
        val ability: Ability
)

@JsonClass(generateAdapter = true)
data class Ability(
        val name: String,
        val url: String
)
