package com.k.shakhriyor.healthpal.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.k.shakhriyor.healthpal.data.store.small_data.TokenStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

object DataModule {

    private val Context.datastore: DataStore<Preferences> by preferencesDataStore("user_preferences")

    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext context: Context): DataStore<Preferences>{
        return context.datastore
    }

    @Provides
    @Singleton
    fun provideTokenStore(dataStore:DataStore<Preferences>): TokenStore{
        return TokenStore(dataStore)
    }




}