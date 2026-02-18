package com.soulinc.corouprac

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val repo = MainRepo()

    private val customCoroutineScope = CoroutineScope(Dispatchers.Default)

    fun doSuccessApiCall() {
        viewModelScope.launch {
            val response = repo.mimicApiCall("1")
        }
    }

    fun performParallelApiCalls() {
        viewModelScope.launch {
            val firstResponse = async { repo.mimicApiCall("one") }
            val secondResponse = async { repo.mimicApiCall("two") }
            val thirdRes = async { repo.mimicApiCall("three") }
            val fourthRes = async { repo.mimicApiCall("4") }
            val fifthRes = async { repo.mimicApiCall("5") }

            println("CorouLogs: First response: ${firstResponse.await()}")
            println("CorouLogs: Second response: ${secondResponse.await()}")
            println("CorouLogs: Third response: ${thirdRes.await()}")
            println("CorouLogs: Fourth response: ${fourthRes.await()}")
            println("CorouLogs: Fifth response: ${fifthRes.await()}")
            println("CorouLogs: --------------------------------------")
        }
    }


    fun performSequentialApiCalls() {
        viewModelScope.launch {
            val firstResponse = repo.mimicApiCall("one")
            val secondResponse = repo.mimicApiCall("two")
            val thirdRes = repo.mimicApiCall("three")
            val fourthRes = repo.mimicApiCall("4")
            val fifthRes = repo.mimicApiCall("5")

            println("CorouLogs: First response: ${firstResponse}")
            println("CorouLogs: Second response: ${secondResponse}")
            println("CorouLogs: Third response: ${thirdRes}")
            println("CorouLogs: Fourth response: ${fourthRes}")
            println("CorouLogs: Fifth response: ${fifthRes}")
            println("CorouLogs: --------------------------------------")
        }
    }

    fun performSequentialCrashingApiCall() {
        viewModelScope.launch {
            val firstResponse = repo.mimicApiCall("1")
            println("CorouLogs: First response: ${firstResponse}")
        }
        viewModelScope.launch {
            val secondResponse = repo.mimicApiCall("two")
            println("CorouLogs: Second response: ${secondResponse}")
        }

        viewModelScope.launch {
            val thirdRes = repo.mimicCrashApiCall("three")
            println("CorouLogs: Third response: ${thirdRes}")
        }
        viewModelScope.launch {
            val fourthRes = repo.mimicApiCall("4")
            println("CorouLogs: Fourth response: ${fourthRes}")
        }
    }
}