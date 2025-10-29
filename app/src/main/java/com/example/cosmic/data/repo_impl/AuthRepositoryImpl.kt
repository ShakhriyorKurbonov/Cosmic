package com.example.cosmic.data.repo_impl

import android.annotation.SuppressLint
import android.content.res.Resources
import android.util.Log
import androidx.lifecycle.MutableLiveData
import com.example.cosmic.domain.model.User
import com.example.cosmic.domain.repo.AuthRepository
import com.example.cosmic.other.common.Constants
import com.example.cosmic.other.states.AuthState
import com.example.cosmic.other.states.DataState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import kotlin.math.log

class AuthRepositoryImpl @Inject constructor(
    private val  firebaseAuth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : AuthRepository {


    override suspend fun signInWithGoogle(idToken: String): AuthState {
        return try {
            val credential = GoogleAuthProvider.getCredential(idToken, null)
           val user= firebaseAuth.signInWithCredential(credential).await()

            val userId=user.user?.uid ?:return AuthState.Error(UserNotFoundException("User not found"))
            val userRef=  firestore.collection(Constants.USERS).document(userId)
            userRef.get().addOnSuccessListener { doc->
                if (!doc.exists()){
                    val image=if (user.user?.photoUrl==null) "" else user.user?.photoUrl.toString()
                    userRef.collection(Constants.PROFILE)
                        .document(Constants.PROFILE_DATA)
                        .set(User(user.user?.email?:"",user.user?.displayName?:"",
                            image,"","Space adventurer",true,0)).addOnCompleteListener {
                            if (!it.isSuccessful){
                                signOut()
                            }
                        }
                }
            }

            AuthState.Success(firebaseAuth.currentUser)
        }catch (e: Exception){
            AuthState.Error(e)
        }
    }

    override suspend fun signInWithEmail(email: String, password: String): AuthState {
        return try {
            firebaseAuth.signInWithEmailAndPassword(email,password).await()
            AuthState.Success(firebaseAuth.currentUser)
        }catch (e: Exception){
            AuthState.Error(e)
        }
    }

    @SuppressLint("SuspiciousIndentation")
    override suspend fun signUpWithEmail(
        full_name: String,
        email: String,
        password: String
    ): AuthState {
        return try {
            firebaseAuth.createUserWithEmailAndPassword(email,password).await()
            val userId=firebaseAuth.currentUser?.uid ?:return AuthState.Error(UserNotFoundException("User not found"))
          val user=  firestore.collection(Constants.USERS).document(userId)
                user.collection(Constants.PROFILE)
                .document(Constants.PROFILE_DATA)
                .set(User(email,full_name,"",password,"Space adventurer",true,0)).addOnCompleteListener {
                    if (!it.isSuccessful){
                        signOut()
                    }
                }
            AuthState.Success(firebaseAuth.currentUser)
        }catch (e: Exception){
            AuthState.Error(e)
        }
    }

    override fun signOut() {
        firebaseAuth.signOut()
        firebaseAuth.currentUser?.delete()
    }

    override fun getCurrentUser(): FirebaseUser? {
        return firebaseAuth.currentUser
    }

    override suspend fun resetPassword(email: String): DataState<Nothing?> {
       return try {
            firebaseAuth.sendPasswordResetEmail(email).await()
            DataState.Success(null)
        }catch (e: Exception){
            DataState.Error(e)
        }
    }



    class UserNotFoundException(message: String): Exception(message)
}