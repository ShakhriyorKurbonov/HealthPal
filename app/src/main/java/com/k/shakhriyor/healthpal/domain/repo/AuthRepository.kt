package com.k.shakhriyor.healthpal.domain.repo

interface AuthRepository {

    suspend fun signIn(email: String,password: String): Boolean

    suspend fun signUp(full_name: String,email: String,password: String): Boolean

}