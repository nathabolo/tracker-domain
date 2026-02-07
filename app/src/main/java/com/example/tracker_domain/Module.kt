package com.example.tracker_domain

import com.example.tracker_domain.usecase.GetArrivalTimeUseCase
import com.example.tracker_domain.usecase.GetBusRouteStopsUseCase
import com.example.tracker_domain.usecase.GetJourneyResultsUseCase
import com.example.tracker_domain.usecase.SearchLocationUseCase
import org.koin.dsl.module

val busTripModule = module {
    factory { GetBusRouteStopsUseCase(get()) }
    factory { GetArrivalTimeUseCase(get()) }
    factory { GetJourneyResultsUseCase(get()) }
    factory { SearchLocationUseCase(get()) }
}