package com.example.cosmic.domain.repo

import androidx.annotation.Nullable
import com.example.cosmic.domain.model.User
import com.example.cosmic.other.states.DataState
import android.net.Uri

interface ProfileRepository {
    suspend fun getProfile(userId: String): DataState<User>
    suspend fun getPoints(userId: String): DataState<List<Int>>
    suspend fun setProgress(userId: String,isShow: Boolean): DataState<Nothing?>

    suspend fun loadImage(uri: Uri,userId: String): DataState<String>
    suspend fun updateProfile(
        userId: String,
        fullName: String,
        bio: String,
        image: String
    ): DataState<Nothing?>

}