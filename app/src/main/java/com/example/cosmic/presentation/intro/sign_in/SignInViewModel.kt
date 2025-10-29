package com.example.cosmic.presentation.intro.sign_in

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cosmic.domain.usecases.GetCurrentUserUseCase
import com.example.cosmic.domain.usecases.sign_in.ResetPasswordUseCase
import com.example.cosmic.domain.usecases.sign_in.SignInWithGoogleUseCase
import com.example.cosmic.domain.usecases.sign_in.SignOutUseCase
import com.example.cosmic.domain.usecases.sign_in.signInWithEmailUseCase
import com.example.cosmic.other.states.AuthState
import com.example.cosmic.other.states.DataState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class SignInViewModel @Inject constructor(
    private val signInWithGoogleUseCase: SignInWithGoogleUseCase,
    private val signOutUseCase: SignOutUseCase,
    private val resetPasswordUseCase: ResetPasswordUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val signInWithEmailUseCase: signInWithEmailUseCase
): ViewModel() {

    private val _loading= MutableLiveData<AuthState>()
    val loading: LiveData<AuthState> get() = _loading
    val resultState= MutableLiveData<AuthState>()
    val resetPasswordResult= MutableLiveData<DataState<Nothing?>>()

    fun signInWithGoogle(context: Context){
       viewModelScope.launch {
           resultState.postValue(signInWithGoogleUseCase(context))
       }
    }

    fun signInWithEmail(email: String,password: String)=viewModelScope.launch{
        _loading.postValue(AuthState.Loading)
        resultState.postValue(signInWithEmailUseCase(email,password))
    }


    fun signOut(){
        signOutUseCase()
    }

    fun getCurrentUser(): FirebaseUser?{
        return getCurrentUserUseCase()
    }

    fun resetPassword(email: String)=viewModelScope.launch{
        resetPasswordResult.postValue(resetPasswordUseCase(email))
    }



}