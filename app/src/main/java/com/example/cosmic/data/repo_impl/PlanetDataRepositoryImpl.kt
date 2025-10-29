package com.example.cosmic.data.repo_impl

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.cosmic.domain.model.get_planet.PlanetData
import com.example.cosmic.domain.repo.PlanetDataRepository
import com.example.cosmic.other.common.Constants
import com.example.cosmic.other.states.DataState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class PlanetDataRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val firebaseAuth: FirebaseAuth
): PlanetDataRepository {

    private val userId=firebaseAuth.currentUser?.uid

    override suspend fun getPlanetData(planetDataId: String): DataState<PlanetData> {
        return try {
            val data=firestore.collection(Constants.PLANETS_DATA).document(planetDataId).get().await()
            val dataObject=data.toObject(PlanetData::class.java)
            if (dataObject!=null){
                DataState.Success(dataObject)
            }else{
                DataState.Error(Exception("Data is null"))
            }
        }catch (e: Exception){
            DataState.Error(e)
        }
    }

    override fun toggleFavorite( planetId: String) {
        val favRef=firestore.collection(Constants.USERS)
            .document(userId?:return)
            .collection(Constants.FAVORITES)
            .document(planetId)

        favRef.get().addOnSuccessListener { doc->
            if (doc.exists()){
                favRef.delete()
            }else{
                val favData=hashMapOf(
                    "planet_id" to planetId
                )
                favRef.set(favData)
            }

        }

    }

    override fun isFavorite(
        planetId: String
    ): LiveData<Boolean> {
        val liveData= MutableLiveData<Boolean>()
        userId?.let {
            val favRef=firestore.collection(Constants.USERS)
                .document(userId)
                .collection(Constants.FAVORITES)
                .document(planetId)

            favRef.addSnapshotListener { snapshot,_->
                liveData.value=snapshot !=null && snapshot.exists()
            }
        }

        return liveData
    }
}