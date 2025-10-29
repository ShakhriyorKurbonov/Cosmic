package com.example.cosmic.domain.usecases.planet_data

import com.example.cosmic.domain.repo.PlanetDataRepository
import javax.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(
    private val planetDataRepository: PlanetDataRepository
) {

    operator fun invoke(planetId: String){
        planetDataRepository.toggleFavorite(planetId)
    }

}