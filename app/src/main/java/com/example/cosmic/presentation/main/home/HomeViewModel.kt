package com.example.cosmic.presentation.main.home

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cosmic.domain.model.User
import com.example.cosmic.domain.model.get_planet.PlanetDetail
import com.example.cosmic.domain.model.get_planet.PlanetListItem
import com.example.cosmic.domain.usecases.home.GetPlanetDetailUseCase
import com.example.cosmic.domain.usecases.home.GetPlanetListItemUseCase
import com.example.cosmic.domain.usecases.home.GetUserUseCase
import com.example.cosmic.domain.usecases.points.AddPointsUseCase
import com.example.cosmic.domain.usecases.sign_in.SignOutUseCase
import com.example.cosmic.other.states.DataState
import com.example.cosmic.other.states.LoadingState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getPlanetListItemUseCase: GetPlanetListItemUseCase,
    private val getPlanetDetailUseCase: GetPlanetDetailUseCase,
    private val getUserUseCase: GetUserUseCase,
    private val signOutUseCase: SignOutUseCase,
    private val addPointsUseCase: AddPointsUseCase
): ViewModel(){

    val loading= MutableLiveData<LoadingState>()
    val detailLoading= MutableLiveData<LoadingState>()
    val result= MutableLiveData<DataState<List<PlanetListItem>>>()
    val detailResult= MutableLiveData<DataState<PlanetDetail>>()
    val userResult= MutableLiveData<DataState<User>>()

    init {
        getPlanetListItem()
    }

    fun getPlanetListItem()=viewModelScope.launch{
       loading.postValue(LoadingState.Loading)
        result.postValue(getPlanetListItemUseCase())
    }

    fun getPlanetDetail(planetId: String)=viewModelScope.launch{
        detailLoading.postValue(LoadingState.Loading)
        detailResult.postValue(getPlanetDetailUseCase(planetId))
    }

    fun getUser()=viewModelScope.launch {
        userResult.postValue(getUserUseCase())
    }

    fun addPoints(planetId: String,points: Int){
        addPointsUseCase(planetId,points)
    }

    fun signOut(){
        signOutUseCase()
    }

}