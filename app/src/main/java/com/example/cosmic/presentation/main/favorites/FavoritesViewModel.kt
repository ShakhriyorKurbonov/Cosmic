package com.example.cosmic.presentation.main.favorites

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cosmic.domain.model.favorites.FavoriteId
import com.example.cosmic.domain.model.get_planet.PlanetDetail
import com.example.cosmic.domain.usecases.favorites.DeleteFavoritesUseCase
import com.example.cosmic.domain.usecases.favorites.GetFavoritesUseCase
import com.example.cosmic.other.states.DataState
import com.example.cosmic.other.states.LoadingState
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val favoritesUseCase: GetFavoritesUseCase,
    private val firebaseAuth: FirebaseAuth,
    private val deleteFavoritesUseCase: DeleteFavoritesUseCase
): ViewModel(){

    val favorites= MutableLiveData<DataState<List<PlanetDetail>>>()
    val loading= MutableLiveData<LoadingState>()




    fun loadFavorites(){
        val userId=firebaseAuth.currentUser?.uid?:return
        viewModelScope.launch {
            loading.postValue(LoadingState.Loading)
            try {
                favorites.postValue(DataState.Success(favoritesUseCase(userId)))
            }catch (e: Exception){
                favorites.postValue(DataState.Error(e))
            }
        }
    }





    fun deleteFavorite(planetId: String){
        val userId=firebaseAuth.currentUser?.uid?:return
        deleteFavoritesUseCase(userId,planetId)
        loadFavorites()
    }

}