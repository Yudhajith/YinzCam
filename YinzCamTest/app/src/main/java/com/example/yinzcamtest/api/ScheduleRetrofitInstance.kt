package com.example.yinzcamtest.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.net.ssl.HostnameVerifier
import javax.net.ssl.SSLSession

private const val HOST_NAME = "files.yinzcam.com.s3.amazonaws.com"
class ScheduleRetrofitInstance {

    private object Verifier : HostnameVerifier {
        override fun verify(p0: String?, p1: SSLSession?): Boolean {
            return p0 == HOST_NAME
        }
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
    }

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .hostnameVerifier(Verifier)
            .addInterceptor(loggingInterceptor)
            .build()
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://files.yinzcam.com.s3.amazonaws.com/iOS/interviews/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
    }

    fun getScheduleService(): ScheduleService {
        return retrofit.create(ScheduleService::class.java)
    }
}

object ScheduleServiceLocator {
    fun getService(): ScheduleService = ScheduleRetrofitInstance().getScheduleService()
}