package com.example.cosmic.domain.usecases.points

import com.example.cosmic.domain.repo.PointsRepository
import javax.inject.Inject

class AddPointsUseCase @Inject constructor(
    private val pointsRepository: PointsRepository
) {

    operator fun invoke(planetId: String,points: Int){
        pointsRepository.addPoint(planetId,points)
    }

}