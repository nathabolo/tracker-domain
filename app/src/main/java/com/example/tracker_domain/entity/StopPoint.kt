package com.example.tracker_domain.entity

import androidx.annotation.Keep

@Keep
data class StopPoint(
    val id: String,
    val name: String,
    val lat: Double,
    val lon: Double
) {
    fun toEntity() = StopPoint(id, name, lat, lon)
}