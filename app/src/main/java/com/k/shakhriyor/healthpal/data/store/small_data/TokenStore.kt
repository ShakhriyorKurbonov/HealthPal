package com.k.shakhriyor.healthpal.data.store.small_data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TokenStore @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {

    companion object{
        private val TOKEN_KEY= stringPreferencesKey("auth_token")
    }

    suspend fun addToken(token: String){
        dataStore.edit { preferencies->
            preferencies[TOKEN_KEY]=token
        }
    }

    fun getToken(): Flow<String>{
        return dataStore.data.map {
            it[TOKEN_KEY]?:""
        }
    }

    suspend fun removeToken(){
        dataStore.edit {
            it.remove(TOKEN_KEY)
        }
    }

}