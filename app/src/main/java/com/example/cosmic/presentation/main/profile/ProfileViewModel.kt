package com.example.cosmic.presentation.main.profile

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cosmic.domain.model.User
import com.example.cosmic.domain.usecases.profile.GetPointsUseCase
import com.example.cosmic.domain.usecases.profile.GetProfileUseCase
import com.example.cosmic.domain.usecases.profile.SetShowProgressUseCase
import com.example.cosmic.other.states.DataState
import com.example.cosmic.other.states.LoadingState
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getProfileUseCase: GetProfileUseCase,
    private val getPointsUseCase: GetPointsUseCase,
    private val setShowProgressUseCase: SetShowProgressUseCase,
    private val firebaseAuth: FirebaseAuth
) : ViewModel(){


    val loading= MutableLiveData<LoadingState>()
    val points= MutableLiveData<DataState<List<Int>>>()
    val user= MutableLiveData<DataState<User>>()
    val pointsLoading= MutableLiveData<LoadingState>()

    val isShowingProgress= MutableLiveData<DataState<Nothing?>>()

    fun getProfile(){
        val uid=firebaseAuth.currentUser?.uid?:return
        viewModelScope.launch {
            loading.value= LoadingState.Loading
            user.postValue(getProfileUseCase(uid))
        }
    }



    fun getPoints(){
        val uid=firebaseAuth.currentUser?.uid?:return
        viewModelScope.launch {
            pointsLoading.postValue(LoadingState.Loading)
            points.postValue(getPointsUseCase(uid))
        }
    }

    fun setShowProgress(isShow: Boolean){
        val uid=firebaseAuth.currentUser?.uid?:return
        viewModelScope.launch {
            isShowingProgress.postValue(setShowProgressUseCase(uid,isShow))
        }
    }



}