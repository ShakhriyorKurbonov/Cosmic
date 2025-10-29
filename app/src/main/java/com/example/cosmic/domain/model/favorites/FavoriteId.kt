package com.example.cosmic.domain.model.favorites

import com.google.gson.annotations.SerializedName

data class FavoriteId(
    @SerializedName("planet_id")
    var planet_id: String
){
    constructor():this("")
}

