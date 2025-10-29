package com.example.cosmic.data.repo_impl

import android.util.Log
import androidx.annotation.Nullable
import com.example.cosmic.domain.model.User
import com.example.cosmic.domain.repo.ProfileRepository
import com.example.cosmic.other.common.Constants
import com.example.cosmic.other.states.DataState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import android.net.Uri
import javax.inject.Inject
import kotlin.collections.forEach

class ProfileRepositoryImpl @Inject constructor(
    private val firebaseFirestore: FirebaseFirestore,
    private val storage: FirebaseStorage
): ProfileRepository {


    override suspend fun getProfile(userId: String): DataState<User> {
      return  try {
          val profileRef=firebaseFirestore.collection(Constants.USERS).document(userId)
          .collection(Constants.PROFILE).document(Constants.PROFILE_DATA)
            val profileSnapshot=profileRef.get().await()
            val user=profileSnapshot.toObject(User::class.java)
            if (user!=null){
                DataState.Success(user)
            }else{
                DataState.Error(Exception("User is null"))
            }
        }catch (e: Exception){
            DataState.Error(e)
        }

    }



    override suspend fun getPoints(userId: String): DataState<List<Int>> {

      return  try {
            val pointsDocs=firebaseFirestore.collection(Constants.USERS)
                .document(userId)
                .collection(Constants.POINTS)
                .get()
                .await()

            val maxPointsDoc=firebaseFirestore.collection(Constants.OTHER)
                .document(Constants.POINTS).get().await()


            val maxPoints=maxPointsDoc.data?.get(Constants.MAX_POINTS).toString().toInt()


            val pointsList=pointsDocs.documents.map { it.data?.get(Constants.POINTS)  }
            var sum=0
            pointsList.forEach {
                sum+=it.toString().toInt()
            }
          DataState.Success(listOf(maxPoints,sum))
        }catch (e: Exception){
          DataState.Error(e)
        }


    }

    override suspend fun setProgress(userId: String,isShow: Boolean): DataState<Nothing?> {
        val profileRef=firebaseFirestore.collection(Constants.USERS)
            .document(userId).collection(Constants.PROFILE)
            .document(Constants.PROFILE_DATA)

     return   try {
            profileRef.update(Constants.SHOW_PROGRESS,isShow).await()
             DataState.Success(null)
        }catch (e: Exception){
            DataState.Error(e)
        }
    }

    override suspend fun loadImage(uri: Uri, userId: String): DataState<String> {
        val storageRef=storage.reference.child("images/$userId/profile_image")
        return try {
            Log.d("QAZ", "loadImage: $uri")
            storageRef.putFile(uri).await()
            val downloadUrl=storageRef.downloadUrl.await()
            DataState.Success(downloadUrl.toString())
        }catch (e: Exception){
            DataState.Error(e)
        }
    }

    override suspend fun updateProfile(
        userId: String,
        fullName: String,
        bio: String,
        image: String
    ): DataState<Nothing?> {
        val profileRef=firebaseFirestore.collection(Constants.USERS).document(userId)
            .collection(Constants.PROFILE).document(Constants.PROFILE_DATA)
        return try {
            profileRef.update(Constants.FULL_NAME,fullName, Constants.BIO,bio, Constants.IMAGE,image).await()
            DataState.Success(null)
        }catch (e: Exception){
            DataState.Error(e)
        }
    }


}