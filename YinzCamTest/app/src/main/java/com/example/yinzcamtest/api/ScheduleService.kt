package com.example.yinzcamtest.api

import com.example.yinzcamtest.model.Response
import retrofit2.http.GET

interface ScheduleService {

    @GET("ScheduleExercise/schedule.json")
    suspend fun getResponse(): Response
}