package com.example.tracker_domain.entity

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class ArrivalTime(
    @SerializedName("vehicleId") val vehicleId: String,
    @SerializedName("accessNodeId") val accessNodeId: String,
    @SerializedName("timeArrivedToStation") val timeArrivedToStation: Int
){
    fun toEntity() = ArrivalTime(vehicleId, accessNodeId, timeArrivedToStation)
}