package com.example.cosmic.domain.usecases.profile

import android.util.Log
import com.example.cosmic.domain.repo.ProfileRepository
import com.example.cosmic.other.states.DataState
import javax.inject.Inject

class UpdateProfileUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) {

    suspend operator fun invoke(userId: String,full_name: String,bio: String,image: String): DataState<Nothing?>{
        Log.d("QAZ", "invoke: ")
        return profileRepository.updateProfile(userId,full_name,bio,image)
    }

}