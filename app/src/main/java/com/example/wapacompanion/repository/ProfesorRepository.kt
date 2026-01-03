package com.example.wapacompanion.repository

import com.example.wapacompanion.data.api.ApiClient
import com.example.wapacompanion.data.model.ProfesorModel
import com.example.wapacompanion.data.response.SimpleResponse

import retrofit2.Response
import okhttp3.ResponseBody

class ProfesorRepository {
    private val profesorService = ApiClient.profesorService

    suspend fun login(request: ProfesorModel): Boolean {
        val response: Response<SimpleResponse> = profesorService.login(request)


        println("Código de respuesta: ${response.code()}")

        println("Body: ${response.body()}")

        println("ErrorBody: ${response.errorBody()?.string()}")

        return response.isSuccessful
    }


    suspend fun registrar(nuevoProfesor: ProfesorModel): Boolean {
        val response: Response<SimpleResponse> = profesorService.registrar(nuevoProfesor)


        println("Código de respuesta registro: ${response.code()}")

        println("Body registro: ${response.body()}")

        println("ErrorBody registro: ${response.errorBody()?.string()}")

        if (response.isSuccessful) {
            println("Registro exitoso: ${response.body()?.message}")
            return true
        } else {

            val errorMsg = response.errorBody()?.string() ?: "Error desconocido en el registro"
            throw Exception(errorMsg)
        }
    }
}