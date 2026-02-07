package com.example.tracker_domain.usecase

import com.example.tracker_domain.entity.BusStopCoordinates
import com.example.tracker_domain.repository.ITripTrackingRepository

class GetBusRouteStopsUseCase(private val repository: ITripTrackingRepository) {
    suspend operator fun invoke(arrivalId: String): Result<BusStopCoordinates> {
       return repository.getBusRouteStops(arrivalId)
       }
    }