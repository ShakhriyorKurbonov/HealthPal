package com.k.shakhriyor.healthpal.presentation.intro_activity.sign_in

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.k.shakhriyor.healthpal.data.store.small_data.TokenStore
import com.k.shakhriyor.healthpal.domain.repo.AuthRepository
import com.k.shakhriyor.healthpal.util.SingleLiveEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import okio.IOException
import javax.inject.Inject


@HiltViewModel

class SignInViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val tokenStore: TokenStore
): ViewModel() {

    val loading= MutableLiveData<Boolean>()
    val events= SingleLiveEvent<Event>()
    val isLoggedIn= MutableLiveData<Boolean>()

    fun signIn(email: String,password: String){
        loading.postValue(true)

        viewModelScope.launch {
            try {
                val result=authRepository.signIn(email,password)
                isLoggedIn.postValue(result)
            }catch (e: Exception){
                when{
                    e is IOException->{
                        events.postValue(Event.ConnectionError)
                    }
                    else->{
                        events.postValue(Event.Error)
                    }
                }
            }finally {
                loading.postValue(false)
            }
        }

    }



    sealed class Event{
        object ConnectionError: Event()
        object Error: Event()
    }

}