package com.example.cosmic.domain.usecases.sign_up

import com.example.cosmic.domain.repo.AuthRepository
import com.example.cosmic.other.states.AuthState
import com.google.firebase.auth.FirebaseUser
import javax.inject.Inject

class signUpWithEmailUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
   suspend operator fun invoke(full_name: String, email: String, password: String): AuthState{
        return authRepository.signUpWithEmail(full_name,email,password)
    }
}