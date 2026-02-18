package com.soulinc.corouprac

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

class MainRepo {

    suspend fun mimicApiCall(item: String): ApiResponse {
        return withContext(Dispatchers.IO) {
            val del = getRandomDelay()
            println("CorouLogs: API call started with $del $item on ${Thread.currentThread().name}")
            delay(del)
            println("CorouLogs: API call completed with $del $item on ${Thread.currentThread().name}")
            println("CorouLogs: ----")
            ApiResponse.Success("API call completed")
        }
    }

    suspend fun mimicCrashApiCall(item: String) {
        withContext(Dispatchers.IO) {
            val del = getRandomDelay()
            println("CorouLogs: API call with crash started with $del $item on ${Thread.currentThread().name}")
            delay(del)
            println("CorouLogs: API call failed and crash with $del on ${Thread.currentThread().name}")
            throw Exception("Unhandled exception")
        }
    }

    suspend fun mimicFailingApiCall(): ApiResponse {
        return withContext(Dispatchers.IO) {
            val del = getRandomDelay()
            delay(del)
            println("CorouLogs: API call failed with $del")
            ApiResponse.Error("API call failed")
        }
    }

    fun getRandomDelay(): Long {
        return (100..1000).random().toLong()
    }
}