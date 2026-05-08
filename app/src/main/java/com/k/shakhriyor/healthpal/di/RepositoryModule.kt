package com.k.shakhriyor.healthpal.di

import com.k.shakhriyor.healthpal.data.repo.AuthRepositoryImpl
import com.k.shakhriyor.healthpal.data.repo.HomeRepositoryImpl
import com.k.shakhriyor.healthpal.domain.repo.AuthRepository
import com.k.shakhriyor.healthpal.domain.repo.HomeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)

abstract class RepositoryModule {

    @Binds
    abstract fun bindAuthRepository(authRepositoryImpl: AuthRepositoryImpl): AuthRepository

    @Binds
    abstract fun bindHomeRepository(homeRepositoryImpl: HomeRepositoryImpl): HomeRepository

}