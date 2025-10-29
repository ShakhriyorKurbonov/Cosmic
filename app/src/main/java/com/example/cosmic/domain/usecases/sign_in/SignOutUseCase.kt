package com.example.cosmic.domain.usecases.sign_in

import com.example.cosmic.domain.repo.AuthRepository
import javax.inject.Inject

class SignOutUseCase @Inject constructor(
  private val  authRepository: AuthRepository
) {

    operator fun invoke(){
        authRepository.signOut()
    }

}