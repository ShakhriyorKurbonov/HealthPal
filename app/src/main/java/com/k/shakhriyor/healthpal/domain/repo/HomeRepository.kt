package com.k.shakhriyor.healthpal.domain.repo

import com.k.shakhriyor.healthpal.domain.model.home.Home

interface HomeRepository {

    suspend fun getHome(): Home

}