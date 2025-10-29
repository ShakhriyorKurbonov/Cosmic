package com.example.cosmic.domain.usecases.sign_in

import android.content.Context
import android.util.Log
import androidx.core.content.ContextCompat.getString
import androidx.credentials.Credential
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.example.cosmic.R
import com.example.cosmic.domain.repo.AuthRepository
import com.example.cosmic.other.states.AuthState
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.Companion.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
import okhttp3.Request
import javax.inject.Inject

class SignInWithGoogleUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {

   suspend operator fun invoke(context: Context): AuthState{

       // Instantiate a Google sign-in request
       val googleIdOption = GetGoogleIdOption.Builder()
           // Your server's client ID, not your Android client ID.
           .setServerClientId(getString(context, R.string.default_web_client_id))
           // Only show accounts previously used to sign in.
           .setFilterByAuthorizedAccounts(false)
           .build()

// Create the Credential Manager request
       val request = GetCredentialRequest.Builder()
           .addCredentialOption(googleIdOption)
           .build()


       val credentialManager = CredentialManager.create(context)
       try {
           val result = credentialManager.getCredential(
               context =context,
               request = request
           )

           val credential = result.credential

           // Check if credential is of type Google ID
           if (credential is CustomCredential && credential.type == TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
               // Create Google ID Token
               val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)

               // Sign in to Firebase with using the token
               return authRepository.signInWithGoogle(googleIdTokenCredential.idToken)
           } else {

               return AuthState.Error(Exception("Credential is not of type Google ID!"))
           }

       } catch (e: Exception) {
           return AuthState.Error(e)
       }


    }

}