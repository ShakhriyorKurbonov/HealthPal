package com.k.shakhriyor.healthpal.domain.model.auth

import com.google.gson.annotations.SerializedName

data class AuthResponse(
    @SerializedName("token")
    val token: String
)
