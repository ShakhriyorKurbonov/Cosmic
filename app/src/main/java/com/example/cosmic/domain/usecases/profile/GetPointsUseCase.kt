package com.example.cosmic.domain.usecases.profile

import com.example.cosmic.domain.repo.ProfileRepository
import com.example.cosmic.other.states.DataState
import javax.inject.Inject

class GetPointsUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) {

  suspend  operator fun invoke(userId: String): DataState<List<Int>>{
      return  profileRepository.getPoints(userId)
    }

}