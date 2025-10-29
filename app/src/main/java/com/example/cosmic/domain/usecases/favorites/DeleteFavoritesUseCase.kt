package com.example.cosmic.domain.usecases.favorites

import com.example.cosmic.domain.repo.FavoritesRepository
import javax.inject.Inject

class DeleteFavoritesUseCase @Inject constructor(
    private val favoritesRepository: FavoritesRepository
) {

    operator fun invoke(userId: String,planetId: String){
        favoritesRepository.deleteFavoritePlanets(userId,planetId)
    }

}