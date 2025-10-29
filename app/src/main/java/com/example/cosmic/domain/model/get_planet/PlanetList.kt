package com.example.cosmic.domain.model.get_planet

import com.google.gson.annotations.SerializedName

data class PlanetListItem(
    @SerializedName("image")
    var image:String,
    @SerializedName("name")
    var name:String,
    @SerializedName("planet_id")
    var planet_id: String,
){
    constructor():this("","","")
}