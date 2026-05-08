package com.k.shakhriyor.healthpal.data.api.auth

import com.k.shakhriyor.healthpal.domain.model.home.Home
import retrofit2.http.GET

interface HomeApi {

    @GET("main_data/home")
    suspend fun getHome(): Home

}