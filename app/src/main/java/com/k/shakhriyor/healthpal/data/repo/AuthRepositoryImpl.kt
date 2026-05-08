package com.k.shakhriyor.healthpal.data.repo

import com.k.shakhriyor.healthpal.data.api.auth.AuthApi
import com.k.shakhriyor.healthpal.data.store.small_data.TokenStore
import com.k.shakhriyor.healthpal.domain.model.auth.SignUpRequest
import com.k.shakhriyor.healthpal.domain.model.auth.SingInRequest
import com.k.shakhriyor.healthpal.domain.repo.AuthRepository
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi,
    private val tokenStore: TokenStore
): AuthRepository{
    override suspend fun signIn(email: String, password: String): Boolean {
        val response=authApi.signIn(SingInRequest(email,password))
        tokenStore.addToken(response.token)
        val token=tokenStore.getToken().firstOrNull()
        return !token.isNullOrBlank()||!token.isNullOrEmpty()
    }

    override suspend fun signUp(
        full_name: String,
        email: String,
        password: String
    ): Boolean {
        val response=authApi.signUp(SignUpRequest(full_name,email,password))
        tokenStore.addToken(response.token)
        val token=tokenStore.getToken().firstOrNull()
        return !token.isNullOrBlank()||!token.isNullOrEmpty()
    }


}