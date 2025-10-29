package com.example.cosmic.presentation

import androidx.lifecycle.ViewModel
import com.example.cosmic.domain.usecases.GetCurrentUserUseCase
import com.google.firebase.auth.FirebaseUser
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SplashActivityViewModel @Inject constructor(
    private val getCurrentUserUseCase: GetCurrentUserUseCase
): ViewModel() {

    fun getUser(): FirebaseUser?{
        return getCurrentUserUseCase()
    }

}