package com.example.mobiletask.repository

import android.content.Context
import com.example.mobiletask.local.AppDatabase
import com.example.mobiletask.local.UserEntity

class AuthRepository(context: Context) {
    private val userDao = AppDatabase.get(context).userDao()

    suspend fun register(name: String, email: String, password: String): Result<Long> {
        return try {
            val existing = userDao.getByEmail(email)
            if (existing != null) {
                Result.failure(Exception("Email already used"))
            } else {
                val id = userDao.insert(UserEntity(email = email, password = password, name = name))
                Result.success(id)
            }
        } catch (e: Exception){
            Result.failure(e)
        }
    }

    suspend fun login(email: String, password: String): Result<UserEntity> {
        return try {
            val user = userDao.login(email, password)
            if (user != null) Result.success(user) else Result.failure(Exception("Email/password salah"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
