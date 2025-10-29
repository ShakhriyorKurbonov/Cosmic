package com.example.cosmic.domain.repo

import com.example.cosmic.domain.model.User
import com.example.cosmic.domain.model.get_planet.PlanetData
import com.example.cosmic.domain.model.get_planet.PlanetDetail
import com.example.cosmic.domain.model.get_planet.PlanetListItem
import com.example.cosmic.other.states.DataState

interface HomeRepository {
   suspend fun getPlanetListItem(): DataState<List<PlanetListItem>>
   suspend fun getPlanetDetail(planetId: String): DataState<PlanetDetail>

   suspend fun getProfile(): DataState<User>
}