package com.example.cosmic.domain.repo

import androidx.lifecycle.LiveData
import com.example.cosmic.domain.model.get_planet.PlanetData
import com.example.cosmic.other.states.DataState

interface PlanetDataRepository {

    suspend fun getPlanetData(planetDataId: String): DataState<PlanetData>
    fun toggleFavorite(planetId: String)
    fun isFavorite(planetId: String): LiveData<Boolean>


}