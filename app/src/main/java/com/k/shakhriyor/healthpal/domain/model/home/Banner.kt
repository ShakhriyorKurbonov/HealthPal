package com.k.shakhriyor.healthpal.domain.model.home


import com.google.gson.annotations.SerializedName

data class Banner(
    @SerializedName("description")
    val description: String,
    @SerializedName("image")
    val image: String,
    @SerializedName("title")
    val title: String
)