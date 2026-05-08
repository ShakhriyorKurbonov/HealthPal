package com.k.shakhriyor.healthpal.domain.model.auth

import com.google.gson.annotations.SerializedName

data class SignUpRequest(
    @SerializedName("full_name")
    val full_name: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("password")
    val password: String
)