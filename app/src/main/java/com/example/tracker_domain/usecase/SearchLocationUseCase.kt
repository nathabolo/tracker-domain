package com.example.tracker_domain.usecase

import com.example.tracker_domain.entity.ArrivalTime
import com.example.tracker_domain.entity.StopPoint
import com.example.tracker_domain.repository.ITripTrackingRepository

class SearchLocationUseCase(private val repository: ITripTrackingRepository) {
    suspend operator fun invoke(query: String): Result<List<StopPoint>> {
        return repository.searchStopPoints(query)
    }
}