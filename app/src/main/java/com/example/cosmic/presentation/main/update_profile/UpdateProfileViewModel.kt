package com.example.cosmic.presentation.main.update_profile

import android.net.Uri
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cosmic.domain.usecases.profile.LoadImageUseCase
import com.example.cosmic.domain.usecases.profile.UpdateProfileUseCase
import com.example.cosmic.other.states.DataState
import com.example.cosmic.other.states.LoadingState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UpdateProfileViewModel @Inject constructor(
    private val updateProfileUseCase: UpdateProfileUseCase,
    private val loadImageUseCase: LoadImageUseCase,
    private val firebaseAuth: FirebaseAuth
): ViewModel() {

    val imageLoading= MutableLiveData<LoadingState>()
    val loading= MutableLiveData<LoadingState>()
    val imageUrl= MutableLiveData<DataState<String>>()
    val updateProfileResponse= MutableLiveData<DataState<Nothing?>>()

    fun uploadImage(uri: Uri){
        val userId=firebaseAuth.currentUser?.uid?:return
        viewModelScope.launch {
            imageLoading.postValue(LoadingState.Loading)
            imageUrl.postValue(loadImageUseCase(uri,userId))
        }
    }

    fun updateProfile(full_name: String,bio: String,image: String){
        val userId=firebaseAuth.currentUser?.uid?:return
        viewModelScope.launch {
            loading.postValue(LoadingState.Loading)
            updateProfileResponse.postValue(updateProfileUseCase(userId,full_name,bio,image))
        }
    }


}