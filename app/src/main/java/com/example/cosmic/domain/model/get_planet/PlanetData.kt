package com.example.cosmic.domain.model.get_planet

import com.google.gson.annotations.SerializedName

data class PlanetData(
    @SerializedName("day_lenth")
    var day_lenth: String,
    @SerializedName("distance")
    var distance:String,
    @SerializedName("grav")
    var grav: String,
    @SerializedName("image")
    var image: String,
    @SerializedName("mass")
    var mass: String,
    @SerializedName("planets_id")
    var planets_id: String,
    @SerializedName("points")
    var points: Int,
    @SerializedName("temp")
    var temp: String,
    @SerializedName("velocity")
    var velocity: String
) {
    constructor():this("","","","","","",0,"","")
}