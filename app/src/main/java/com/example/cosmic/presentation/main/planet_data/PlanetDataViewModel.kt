package com.example.cosmic.presentation.main.planet_data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cosmic.domain.model.get_planet.PlanetData
import com.example.cosmic.domain.usecases.planet_data.GetPlanetDataUseCase
import com.example.cosmic.domain.usecases.planet_data.IsFavoriteUseCase
import com.example.cosmic.domain.usecases.planet_data.ToggleFavoriteUseCase
import com.example.cosmic.domain.usecases.points.AddPointsUseCase
import com.example.cosmic.other.states.DataState
import com.example.cosmic.other.states.LoadingState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlanetDataViewModel @Inject constructor(
    private val getPlanetDataUseCase: GetPlanetDataUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val isFavoriteUseCase: IsFavoriteUseCase,
    private val addPointsUseCase: AddPointsUseCase
): ViewModel() {

    val loading= MutableLiveData<LoadingState>()
    val resultData= MutableLiveData<DataState<PlanetData>>()

    fun getPlanetData(planetDataId: String)=viewModelScope.launch{
        loading.postValue(LoadingState.Loading)
        resultData.postValue(getPlanetDataUseCase(planetDataId))
    }

    fun toggleFavorite(planetId: String){
        toggleFavoriteUseCase(planetId)
    }

    fun isFavorite(planetId: String): LiveData<Boolean>{
        return isFavoriteUseCase(planetId)
    }

    fun addPoints(planetId: String,points: Int){
        addPointsUseCase("${planetId}_data",points)
    }

}