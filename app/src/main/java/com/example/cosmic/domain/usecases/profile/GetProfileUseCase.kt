package com.example.cosmic.domain.usecases.profile

import com.example.cosmic.domain.model.User
import com.example.cosmic.domain.repo.ProfileRepository
import com.example.cosmic.other.states.DataState
import javax.inject.Inject

class GetProfileUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) {

    suspend operator fun invoke(userId: String): DataState<User>{
        return profileRepository.getProfile(userId)
    }

}