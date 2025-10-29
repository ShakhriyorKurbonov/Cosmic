package com.example.cosmic.data.repo_impl

import com.example.cosmic.domain.model.User
import com.example.cosmic.domain.model.get_planet.PlanetData
import com.example.cosmic.domain.model.get_planet.PlanetDetail
import com.example.cosmic.domain.model.get_planet.PlanetListItem
import com.example.cosmic.domain.repo.HomeRepository
import com.example.cosmic.other.common.Constants
import com.example.cosmic.other.states.DataState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObject
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val firebaseAuth: FirebaseAuth
): HomeRepository {
    override suspend fun getPlanetListItem(): DataState<List<PlanetListItem>> {
        return try {
           val s= firestore.collection(Constants.PLANET_LIST).get().await()

            val dataList=mutableListOf<PlanetListItem>()
           s.documents.forEach {
              val d= it.toObject(PlanetListItem::class.java)
               if (d!=null){
                   dataList.add(d)
               }
           }
            DataState.Success(dataList)
        }catch (e:Exception){
            DataState.Error(e)
        }
    }

    override suspend fun getPlanetDetail(planetId: String): DataState<PlanetDetail> {
        return try {
            val data=firestore.collection(Constants.PLANETS).document(planetId).get().await()
            val dataObject=data.toObject(PlanetDetail::class.java)
            if (dataObject!=null){
                DataState.Success(dataObject)
            }else{
                DataState.Error(Exception("Data is null"))
            }
        }catch (e: Exception){
            DataState.Error(e)
        }
    }



    override suspend fun getProfile(): DataState<User> {
        return try {
            val uId: String?=firebaseAuth.currentUser?.uid
            if (uId!=null){
                val userData=firestore.collection(Constants.USERS)
                    .document(uId)
                    .collection(Constants.PROFILE)
                    .document(Constants.PROFILE_DATA).get().await()
                val userObject=userData.toObject(User::class.java)
                if (userObject!=null){
                    DataState.Success(userObject)
                }else{
                    DataState.Error(Exception("Data is null"))
                }
            }else{
                DataState.Error(Exception("User is null"))
            }

        }catch (e: Exception){
            DataState.Error(e)
        }
    }

}