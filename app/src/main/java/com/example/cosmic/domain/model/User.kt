package com.example.cosmic.domain.model

import com.google.gson.annotations.SerializedName

data class User(
    @SerializedName("email")
    val email: String,
    @SerializedName("full_name")
    val full_name: String,
    @SerializedName("image")
    val image: String,
    @SerializedName("password")
    val password: String,
    @SerializedName("bio")
    val bio: String,
    @SerializedName("show_progress")
    val show_progress: Boolean,
    @SerializedName("points")
    var points:Int
){
    constructor():this("","","","","",false,0)
}
