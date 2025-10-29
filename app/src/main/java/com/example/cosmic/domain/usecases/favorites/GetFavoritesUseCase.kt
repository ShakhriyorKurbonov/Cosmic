package com.example.cosmic.domain.usecases.favorites

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.cosmic.domain.model.favorites.FavoriteId
import com.example.cosmic.domain.model.get_planet.PlanetDetail
import com.example.cosmic.domain.repo.FavoritesRepository
import com.example.cosmic.other.states.DataState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentSnapshot
import javax.inject.Inject

class GetFavoritesUseCase @Inject constructor(
    private val favoritesRepository: FavoritesRepository
) {
   suspend operator fun invoke(userId: String): List<PlanetDetail>{
       return favoritesRepository.getFavoritePlanets(userId)
    }

}