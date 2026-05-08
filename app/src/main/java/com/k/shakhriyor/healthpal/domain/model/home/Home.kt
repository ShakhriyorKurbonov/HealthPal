package com.k.shakhriyor.healthpal.domain.model.home


import com.google.gson.annotations.SerializedName

data class Home(
    @SerializedName("banners")
    val banners: List<Banner>,
    @SerializedName("categories")
    val categories: List<Category>,
    @SerializedName("nearby_medical_centers")
    val nearbyMedicalCenters: List<NearbyMedicalCenter>
)