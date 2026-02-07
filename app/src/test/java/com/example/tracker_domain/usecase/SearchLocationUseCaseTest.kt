package com.example.tracker_domain.usecase

import com.example.tracker_domain.entity.StopPoint
import com.example.tracker_domain.repository.ITripTrackingRepository
import com.example.tracker_domain.usecase.TestCaseSearchLocation.MOCK_QUERY
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert
import org.junit.Before
import org.junit.Test

class SearchLocationUseCaseTest {
    private val mockRepository = mockk<ITripTrackingRepository>()
    private lateinit var useCase: SearchLocationUseCase

    @Before
    fun setup() {
        useCase = SearchLocationUseCase(repository = mockRepository)
    }

    @Test
    fun `invoke returns empty list when no matches found`() {
        coEvery { mockRepository.searchStopPoints(any()) } returns Result.success(emptyList())

        val result = runBlocking { useCase("Unknown Place") }

        Assert.assertTrue(result.getOrNull()?.isEmpty() == true)
    }

    @Test
    fun `invoke returns failure when search service is down`() {
        val mockThrowable = Throwable("Service Unavailable")
        coEvery { mockRepository.searchStopPoints(any()) } returns Result.failure(mockThrowable)

        val result = runBlocking { useCase(MOCK_QUERY) }

        Assert.assertEquals(mockThrowable, result.exceptionOrNull())
    }

    @Test
    fun `invoke returns success when matches are found`() {
        val mockList = listOf(mockk<StopPoint>(), mockk<StopPoint>())
        coEvery { mockRepository.searchStopPoints(any()) } returns Result.success(mockList)

        val result = runBlocking { useCase(MOCK_QUERY) }

        Assert.assertEquals(2, result.getOrNull()?.size)
    }
}

object TestCaseSearchLocation {
    const val MOCK_QUERY = "Victoria"
}