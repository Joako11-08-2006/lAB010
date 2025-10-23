package com.casas.semana10_servicios.data.repository

import com.casas.semana10_servicios.data.model.User
import com.casas.semana10_servicios.data.remote.ApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Repositorio que maneja la fuente de datos de usuarios
 * Encapsula la lógica de acceso a datos y configuración de Retrofit
 */
class UserRepository {

    // Configuración de Retrofit
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://jsonplaceholder.typicode.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // Instancia de ApiService
    private val apiService: ApiService = retrofit.create(ApiService::class.java)

    // Función suspendida que obtiene la lista de usuarios
    suspend fun getUsers(): List<User> = apiService.getUsers()
}