package com.example.cosmic.domain.model.get_planet

import com.google.gson.annotations.SerializedName

data class PlanetDetail(
    var id: String,
    @SerializedName("description")
    var description:String,
    @SerializedName("image")
    var image:String,
    @SerializedName("name")
    var name:String,
    @SerializedName("planet_data_id")
    var planet_data_id:String,
    @SerializedName("points")
    var points:Int,
    @SerializedName("title")
    var title:String,
){
    constructor():this("","","","","",0,"")
}
