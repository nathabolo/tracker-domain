package com.example.tracker_domain.usecase

import com.example.tracker_domain.entity.BusStopCoordinates
import com.example.tracker_domain.repository.ITripTrackingRepository
import com.example.tracker_domain.usecase.TestCaseBusSTop.MOCK_ARRIVAL_ID
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert
import org.junit.Before
import org.junit.Test

class GetBusRouteStopsUseCaseTest {
    private val mockRepository = mockk<ITripTrackingRepository>()
    private lateinit var useCase: GetBusRouteStopsUseCase

    @Before
    fun setup() {
        useCase = GetBusRouteStopsUseCase(repository = mockRepository)
    }

    @Test
    fun `invoke returns failure when repository fails`() {
        val mockThrowable = Throwable("Network Error")
        coEvery { mockRepository.getBusRouteStops(any()) } returns Result.failure(mockThrowable)

        val result = runBlocking { useCase(MOCK_ARRIVAL_ID) }

        Assert.assertEquals(mockThrowable, result.exceptionOrNull())
    }

    @Test
    fun `invoke returns success when repository returns coordinates`() {
        val mockCoords = mockk<BusStopCoordinates>()
        coEvery { mockRepository.getBusRouteStops(any()) } returns Result.success(mockCoords)

        val result = runBlocking { useCase(MOCK_ARRIVAL_ID) }

        Assert.assertTrue(result.isSuccess)
        Assert.assertEquals(mockCoords, result.getOrNull())
    }
}

object TestCaseBusSTop {
    const val MOCK_ARRIVAL_ID = "line-123"
}