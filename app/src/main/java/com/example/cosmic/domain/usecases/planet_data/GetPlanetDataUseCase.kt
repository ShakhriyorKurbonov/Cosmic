package com.example.cosmic.domain.usecases.planet_data

import com.example.cosmic.domain.model.get_planet.PlanetData
import com.example.cosmic.domain.repo.HomeRepository
import com.example.cosmic.domain.repo.PlanetDataRepository
import com.example.cosmic.other.states.DataState
import javax.inject.Inject

class GetPlanetDataUseCase @Inject constructor(
    private val planetDataRepository: PlanetDataRepository
) {
    suspend operator fun invoke(planetDataId: String): DataState<PlanetData>{
        return planetDataRepository.getPlanetData(planetDataId)
    }
}