package com.example.cosmic.other.states

import com.google.firebase.auth.FirebaseUser

sealed class AuthState {
    object Loading: AuthState()
    object UnLoading: AuthState()
    data class Success(val user: FirebaseUser?): AuthState()
    data class Error(val exception: Exception?): AuthState()
    object Idle: AuthState()

}