package com.example.tracker_domain.usecase

import com.example.tracker_domain.entity.ArrivalTime
import com.example.tracker_domain.repository.ITripTrackingRepository

class GetArrivalTimeUseCase(private val repository: ITripTrackingRepository) {
    suspend operator fun invoke(arrivalId: String): Result<ArrivalTime> {
        return repository.getArrivalTime(arrivalId)
    }
}