package com.example.cosmic.domain.usecases.home

import androidx.datastore.core.DataStore
import com.example.cosmic.domain.model.get_planet.PlanetListItem
import com.example.cosmic.domain.repo.HomeRepository
import com.example.cosmic.other.states.DataState
import javax.inject.Inject

class GetPlanetListItemUseCase @Inject constructor(
    private val homeRepository: HomeRepository
) {

   suspend operator fun invoke(): DataState<List<PlanetListItem>>{
        return homeRepository.getPlanetListItem()
    }

}