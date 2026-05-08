package com.k.shakhriyor.healthpal.domain.model.home


import com.google.gson.annotations.SerializedName

data class NearbyMedicalCenter(
    @SerializedName("image")
    val image: String,
    @SerializedName("name")
    val name: String
)