package com.k.shakhriyor.healthpal.presentation.main_activity.home

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.k.shakhriyor.healthpal.domain.model.home.Home
import com.k.shakhriyor.healthpal.domain.repo.HomeRepository
import com.k.shakhriyor.healthpal.presentation.intro_activity.sign_in.SignInViewModel
import com.k.shakhriyor.healthpal.presentation.intro_activity.sign_in.SignInViewModel.Event
import com.k.shakhriyor.healthpal.util.SingleLiveEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import okio.IOException
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeRepository: HomeRepository
): ViewModel() {

    val loading= MutableLiveData<Boolean>()
    val error= MutableLiveData<Boolean>()
    val liveData= MutableLiveData<Home>()
    val viewVisibility= MutableLiveData<Boolean>()
    val events= SingleLiveEvent<SignInViewModel.Event>()


    fun getHome() {
        loading.postValue(true)
        error.postValue(false)
        viewVisibility.postValue(false)
        viewModelScope.launch {
            try {

                val data=homeRepository.getHome()
                liveData.postValue(data)
                viewVisibility.postValue(true)
            }catch (e: Exception){
                error.postValue(true)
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

}