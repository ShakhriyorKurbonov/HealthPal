package com.k.shakhriyor.healthpal.data.repo

import com.k.shakhriyor.healthpal.data.api.auth.HomeApi
import com.k.shakhriyor.healthpal.domain.model.home.Home
import com.k.shakhriyor.healthpal.domain.repo.HomeRepository
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val homeApi: HomeApi
): HomeRepository {
    override suspend fun getHome(): Home {
        return homeApi.getHome()
    }
}