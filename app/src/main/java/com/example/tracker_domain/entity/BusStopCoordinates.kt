package com.example.tracker_domain.entity

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class BusStopCoordinates(
    @SerializedName("vehicleId") val vehicleId: String,
    @SerializedName("latitude") val latitude: Double,
    @SerializedName("longitude") val longitude: Double,
    @SerializedName("movementTime") val movementTime: Int
) {
    fun toEntity() = BusStopCoordinates(vehicleId,
        latitude, longitude, movementTime)
}