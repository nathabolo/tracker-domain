package com.example.tracker_domain.entity

import androidx.annotation.Keep

@Keep
data class RouteJouney(
    val journeys: List<JourneyOption>
) {
    fun toEntity() = RouteJouney(journeys.map { it })
}

@Keep
data class JourneyOption(val legs: List<Leg>)

@Keep
data class Leg(val instruction: String, val lineId: String, val departureStopId: String)

@Keep
data class RouteSequence(val lineId: String, val stops: List<BusStopCoordinates>)