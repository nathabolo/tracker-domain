package com.example.tracker_domain.usecase

import com.example.tracker_domain.entity.ArrivalTime
import com.example.tracker_domain.repository.ITripTrackingRepository
import com.example.tracker_domain.usecase.GetArrivalTimeUseCaseTest.TestCaseArrivalTime.MOCK_ID
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert
import org.junit.Before
import org.junit.Test

class GetArrivalTimeUseCaseTest {
    private val mockRepository = mockk<ITripTrackingRepository>()
    private lateinit var useCase: GetArrivalTimeUseCase

    @Before
    fun setup() {
        useCase = GetArrivalTimeUseCase(repository = mockRepository)
    }

    @Test
    fun `invoke returns failure when repository fails`() {
        val mockThrowable = Throwable("API Error")
        coEvery { mockRepository.getArrivalTime(any()) } returns Result.failure(mockThrowable)

        val result = runBlocking { useCase(MOCK_ID) }

        Assert.assertTrue(result.isFailure)
        Assert.assertEquals(mockThrowable, result.exceptionOrNull())
    }

    @Test
    fun `invoke returns success when repository returns success`() {
        val mockData = mockk<ArrivalTime>()
        coEvery { mockRepository.getArrivalTime(any()) } returns Result.success(mockData)

        val result = runBlocking { useCase(MOCK_ID) }

        Assert.assertTrue(result.isSuccess)
        Assert.assertEquals(mockData, result.getOrNull())
    }

    object TestCaseArrivalTime {
        const val MOCK_ID = "mock-id"
    }
}