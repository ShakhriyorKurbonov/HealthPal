package com.k.shakhriyor.healthpal.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import com.k.shakhriyor.healthpal.data.store.small_data.TokenStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val tokenStore: TokenStore
): ViewModel() {

    val isLoggedIn= liveData<Boolean> {
        val token = tokenStore.getToken().firstOrNull()
        Log.d("QAZ", "token: $token")
        emit(!token.isNullOrBlank() || !token.isNullOrEmpty())
    }




}