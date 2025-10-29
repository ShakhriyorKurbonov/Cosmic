package com.example.cosmic.data.repo_impl

import android.util.Log
import androidx.datastore.core.DataStore
import com.example.cosmic.domain.model.favorites.FavoriteId
import com.example.cosmic.domain.model.get_planet.PlanetData
import com.example.cosmic.domain.model.get_planet.PlanetDetail
import com.example.cosmic.domain.repo.FavoritesRepository
import com.example.cosmic.other.common.Constants
import com.example.cosmic.other.states.DataState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldPath
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import kotlin.collections.emptyList

class FavoriteRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
): FavoritesRepository {





    override suspend fun getFavoritePlanets(userId: String): List<PlanetDetail> {
        // 1. favorites dan postId larni olamiz
        val favDocs = firestore.collection(Constants.USERS)
            .document(userId)
            .collection(Constants.FAVORITES)
            .get()
            .await()

        val ids = favDocs.documents.map { it.id }


        if (ids.isEmpty()) return emptyList()

        // 2. posts kolleksiyasidan shu ID larni olish
        val postsSnapshot = firestore.collection(Constants.PLANETS)
            .whereIn(FieldPath.documentId(), ids)
            .get()
            .await()

        return postsSnapshot.documents.map { doc->
            val planetDetail=doc.toObject(PlanetDetail::class.java)!!
            planetDetail.id=doc.id
            planetDetail
        }
    }

    override fun deleteFavoritePlanets(userId: String, planetId: String) {
        val favRef=firestore.collection(Constants.USERS)
            .document(userId)
            .collection(Constants.FAVORITES)
            .document(planetId)

        favRef.delete()

    }


}
