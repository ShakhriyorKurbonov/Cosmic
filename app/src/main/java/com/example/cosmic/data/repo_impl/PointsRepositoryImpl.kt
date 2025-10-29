package com.example.cosmic.data.repo_impl

import com.example.cosmic.domain.repo.PointsRepository
import com.example.cosmic.other.common.Constants
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import javax.inject.Inject

class PointsRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val firebaseAuth: FirebaseAuth
) : PointsRepository {

    private val userId=firebaseAuth.currentUser?.uid

    override fun addPoint(planetId: String, points: Int) {
        val pointsRef=firestore.collection(Constants.USERS)
            .document(userId?:return)
            .collection(Constants.POINTS)
            .document(planetId)

        pointsRef.get().addOnSuccessListener { doc->
            if (!doc.exists()){
                val pointsData=hashMapOf(
                    "points" to points
                )
                pointsRef.set(pointsData)
            }
        }

    }


}