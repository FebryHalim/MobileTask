package com.example.mobiletask.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context

@Database(entities = [UserEntity::class, PokemonEntity::class, PokemonDetailEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun pokemonDao(): PokemonDao

    companion object {
        @Volatile private var INST: AppDatabase? = null
        fun get(context: Context): AppDatabase {
            return INST ?: synchronized(this) {
                val db = Room.databaseBuilder(context, AppDatabase::class.java, "poke_db").build()
                INST = db
                db
            }
        }
    }
}
