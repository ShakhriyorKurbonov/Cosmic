package com.example.cosmic.domain.usecases.sign_in

import com.example.cosmic.domain.repo.AuthRepository
import com.example.cosmic.other.states.AuthState
import com.google.firebase.auth.FirebaseUser
import javax.inject.Inject

class signInWithEmailUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
   suspend operator fun invoke(email: String,password: String): AuthState{
        return authRepository.signInWithEmail(email,password)
    }
}