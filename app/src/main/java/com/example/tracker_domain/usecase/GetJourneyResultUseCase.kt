package com.example.tracker_domain.usecase

import com.example.tracker_domain.entity.RouteJouney
import com.example.tracker_domain.repository.ITripTrackingRepository

class GetJourneyResultsUseCase(private val repository: ITripTrackingRepository) {
    suspend operator fun invoke(from: String, to: String): Result<RouteJouney> {
        return repository.getJourney(from, to)
    }
}