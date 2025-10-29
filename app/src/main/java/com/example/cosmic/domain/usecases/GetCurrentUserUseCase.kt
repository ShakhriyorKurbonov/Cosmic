package com.example.cosmic.domain.usecases

import com.example.cosmic.domain.repo.AuthRepository
import com.google.firebase.auth.FirebaseUser
import javax.inject.Inject

class GetCurrentUserUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    operator fun invoke(): FirebaseUser?{
       return authRepository.getCurrentUser()
    }
}