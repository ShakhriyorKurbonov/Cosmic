package com.example.cosmic.domain.usecases.home

import com.example.cosmic.domain.model.get_planet.PlanetDetail
import com.example.cosmic.domain.repo.HomeRepository
import com.example.cosmic.other.states.DataState
import javax.inject.Inject

class GetPlanetDetailUseCase @Inject constructor(
    private val homeRepository: HomeRepository
) {
    suspend operator fun invoke(planetId: String): DataState<PlanetDetail>{
        return homeRepository.getPlanetDetail(planetId)
    }
}