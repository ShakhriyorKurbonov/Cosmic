package com.example.cosmic.domain.repo

import androidx.datastore.core.DataStore
import com.example.cosmic.domain.model.favorites.FavoriteId
import com.example.cosmic.domain.model.get_planet.PlanetDetail
import com.google.firebase.firestore.DocumentSnapshot

interface FavoritesRepository {
   suspend  fun getFavoritePlanets(userId: String): List<PlanetDetail>
   fun deleteFavoritePlanets(userId: String,planetId: String)


}