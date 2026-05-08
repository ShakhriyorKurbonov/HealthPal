package com.k.shakhriyor.healthpal.data.api.auth

import com.k.shakhriyor.healthpal.domain.model.auth.AuthResponse
import com.k.shakhriyor.healthpal.domain.model.auth.SignUpRequest
import com.k.shakhriyor.healthpal.domain.model.auth.SingInRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("auth/sign_in")
    suspend fun signIn(@Body signInRequest: SingInRequest): AuthResponse

    @POST("auth/sign_up")
    suspend fun signUp(@Body signUpRequest: SignUpRequest): AuthResponse

}