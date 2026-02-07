package com.example.tracker_domain.usecase

import com.example.tracker_domain.entity.RouteJouney
import com.example.tracker_domain.repository.ITripTrackingRepository
import com.example.tracker_domain.usecase.TestCaseJourneyResult.MOCK_DESTINATION
import com.example.tracker_domain.usecase.TestCaseJourneyResult.MOCK_ORIGIN
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert
import org.junit.Before
import org.junit.Test

class GetJourneyResultUseCaseTest {
    private val mockRepository = mockk<ITripTrackingRepository>()
    private lateinit var useCase: GetJourneyResultsUseCase

    @Before
    fun setup() {
        useCase = GetJourneyResultsUseCase(repository = mockRepository)
    }

    @Test
    fun `invoke returns failure when journey planning fails`() {
        val mockThrowable = Throwable("No routes found")
        coEvery { mockRepository.getJourney(any(), any()) } returns Result.failure(mockThrowable)

        val result = runBlocking { useCase(MOCK_ORIGIN, MOCK_DESTINATION) }

        Assert.assertTrue(result.isFailure)
    }

    @Test
    fun `invoke returns success when journey is found`() {
        val mockJourney = mockk<RouteJouney>()
        coEvery { mockRepository.getJourney(any(), any()) } returns Result.success(mockJourney)

        val result = runBlocking { useCase(MOCK_ORIGIN, MOCK_DESTINATION) }

        Assert.assertTrue(result.isSuccess)
        Assert.assertEquals(mockJourney, result.getOrNull())
    }
}

object TestCaseJourneyResult {
    const val MOCK_ORIGIN = "Origin"
    const val MOCK_DESTINATION= "Destination"
}