package com.example.yinzcamtest

import com.example.yinzcamtest.api.ScheduleService
import com.example.yinzcamtest.model.GameSectionInfo
import com.example.yinzcamtest.model.Response
import com.example.yinzcamtest.model.Team
import com.example.yinzcamtest.model.YinzNode
import com.example.yinzcamtest.viewmodel.ScheduleViewModel
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.mockk
import io.mockk.unmockkAll
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

class ScheduleViewModelTest {
    private lateinit var viewModel: ScheduleViewModel

    private var mockService = mockk<ScheduleService>(relaxed = true).apply {
        coEvery { getResponse() } returns getMockResponse()
    }

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = ScheduleViewModel(service = mockService, dispatcher = testDispatcher)
    }

    @Test
    fun `test getScheduleResponse is set to Loading at initialization`() {
        assertThat(viewModel.scheduleData.value).isInstanceOf(ScheduleViewModel.ViewState.Loading::class.java)
    }

    @Test
    fun `test getScheduleResponse is set to Success when fetch succeeds`() = runTest {
        viewModel.getScheduleResponse()

        testDispatcher.scheduler.advanceUntilIdle()

        val result = viewModel.scheduleData.value
        assertThat(result).isEqualTo(ScheduleViewModel.ViewState.Success(getMockResponse()))
    }

    @Test
    fun `test getScheduleResponse fails`() = runTest {
        coEvery { mockService.getResponse() } throws Exception("Failed")

        val viewModel = ScheduleViewModel(
            service = mockService,
            dispatcher = testDispatcher
        )

        viewModel.getScheduleResponse()
        testDispatcher.scheduler.advanceUntilIdle()

        assertThat(viewModel.scheduleData.value).isEqualTo(ScheduleViewModel.ViewState.Failure("Failed"))
    }

    private fun getMockResponse(): Response {
        val response = Response(
            team = Team(
                triCode = "GB",
                fullName = "Green Bay Packers",
                name = "PACKERS",
                city = "Green Bay",
                record = "13-3",
                wins = "13",
                losses = "3",
                winPercentage = ".813",
                primaryColor = "#203731"
            ),
            defaultGameId = 123445677,
            gameSectionInfo = listOf(
                GameSectionInfo(
                    heading = "Heading",
                    gameList = emptyList()
                )
            ),
            filters = emptyList(),
            yinzNode = YinzNode(
                inVenue = false,
                venueStatus = "",
                carrier = "",
                ads = "",
                generated = ""
            ),
        )

        return response
    }

    @After
    fun cleanUp() {
        Dispatchers.resetMain()
        unmockkAll()
    }
}