package com.example.yinzcamtest.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yinzcamtest.api.ScheduleService
import com.example.yinzcamtest.api.ScheduleServiceLocator
import com.example.yinzcamtest.model.Response
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ScheduleViewModel(
    private val service: ScheduleService = ScheduleServiceLocator.getService(),
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) : ViewModel() {

    private val _scheduleData: MutableStateFlow<ViewState> = MutableStateFlow(ViewState.Loading)

    val scheduleData = _scheduleData.asStateFlow()

    fun getScheduleResponse() {
        viewModelScope.launch(dispatcher) {
            try {
                val response = service.getResponse()
                _scheduleData.value = ViewState.Success(
                    response = response
                )

            } catch (e: Exception) {
                _scheduleData.value = ViewState.Failure(
                    errorMessage = e.message
                )
            }
        }
    }

    sealed class ViewState {
        data object Loading: ViewState()

        data class Success(
            val response: Response
        ): ViewState()

        data class Failure(
            val errorMessage: String?
        ): ViewState()
    }
}