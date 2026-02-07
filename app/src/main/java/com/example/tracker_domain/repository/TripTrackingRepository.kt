package com.example.tracker_domain.repository

import com.example.tracker_domain.entity.ArrivalTime
import com.example.tracker_domain.entity.BusStopCoordinates
import com.example.tracker_domain.entity.RouteJouney
import com.example.tracker_domain.entity.StopPoint

interface ITripTrackingRepository {
    suspend fun getArrivalTime(arrivalId: String): Result<ArrivalTime>
    suspend fun getBusRouteStops(arrivalId: String): Result<BusStopCoordinates>
    suspend fun searchStopPoints(query: String): Result<List<StopPoint>>
    suspend fun getJourney(from: String, to: String): Result<RouteJouney>
    fun getRecentSearches(): List<String>
}

sealed class TripResult {
    data class ResultSuccess(val domain: String, val statusCode: String) : TripResult()
    data class ApiError(val domain: String, val statusCode: String) : TripResult()
}