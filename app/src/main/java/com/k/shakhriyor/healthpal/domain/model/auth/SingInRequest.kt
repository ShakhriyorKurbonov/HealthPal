package com.k.shakhriyor.healthpal.domain.model.auth

import com.google.gson.annotations.SerializedName

data class SingInRequest(
    @SerializedName("email")
    val email: String,
    @SerializedName("password")
    val password: String
)