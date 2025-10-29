package com.example.cosmic.presentation.intro.sign_up

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cosmic.domain.usecases.GetCurrentUserUseCase
import com.example.cosmic.domain.usecases.sign_in.SignInWithGoogleUseCase
import com.example.cosmic.domain.usecases.sign_in.signUpWithEmailUseCase
import com.example.cosmic.other.states.AuthState
import com.google.firebase.auth.FirebaseUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val signUpWithEmailUseCase: signUpWithEmailUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val signInWithGoogleUseCase: SignInWithGoogleUseCase
) : ViewModel() {

    val loading= MutableLiveData<AuthState>()
    val resultState= MutableLiveData<AuthState>()

    fun signInWithGoogle(context: Context){
        viewModelScope.launch {
            resultState.postValue(signInWithGoogleUseCase(context))
        }
    }
    fun signUpWithEmail(full_name:String,email: String,password: String)=viewModelScope.launch{
        loading.postValue(AuthState.Loading)
        resultState.postValue(signUpWithEmailUseCase(full_name,email,password))
    }

    fun getUser(): FirebaseUser?{
        return getCurrentUserUseCase()
    }

}