package com.example.cosmic.domain.usecases.sign_in

import com.example.cosmic.domain.repo.AuthRepository
import com.example.cosmic.other.states.DataState
import javax.inject.Inject

class ResetPasswordUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke(email: String): DataState<Nothing?>{
        return authRepository.resetPassword(email)
    }

}