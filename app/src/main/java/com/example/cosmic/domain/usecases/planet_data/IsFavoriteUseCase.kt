package com.example.cosmic.domain.usecases.planet_data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.liveData
import com.example.cosmic.domain.repo.PlanetDataRepository
import javax.inject.Inject

class IsFavoriteUseCase @Inject constructor(
    private val planetDataRepository: PlanetDataRepository
) {

    operator fun invoke(planetId: String): LiveData<Boolean>{
        return   if (planetId!=""){
            planetDataRepository.isFavorite(planetId)
        }else MutableLiveData<Boolean>(false)

    }

}