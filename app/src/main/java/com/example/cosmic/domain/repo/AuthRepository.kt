package com.example.cosmic.domain.repo

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import com.example.cosmic.other.states.AuthState
import com.example.cosmic.other.states.DataState
import com.google.firebase.auth.FirebaseUser

interface AuthRepository {
    suspend fun signInWithGoogle(idToken: String): AuthState
   suspend  fun signInWithEmail(email: String,password: String): AuthState
   suspend  fun signUpWithEmail(full_name:String,email: String,password: String): AuthState
    fun signOut()
    fun getCurrentUser(): FirebaseUser?
   suspend fun resetPassword(email: String): DataState<Nothing?>

}