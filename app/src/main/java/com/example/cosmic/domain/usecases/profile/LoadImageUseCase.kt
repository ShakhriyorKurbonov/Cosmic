package com.example.cosmic.domain.usecases.profile

import android.net.Uri
import com.example.cosmic.domain.repo.ProfileRepository
import com.example.cosmic.other.states.DataState
import javax.inject.Inject

class LoadImageUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) {

    suspend operator fun invoke(uri: Uri,userId: String): DataState<String>{
        return profileRepository.loadImage(uri,userId)
    }

}