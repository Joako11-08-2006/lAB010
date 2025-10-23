package com.casas.semana10_servicios.data.remote

import com.casas.semana10_servicios.data.model.User
import retrofit2.http.GET

/**
 * Interfaz que define los endpoints de la API
 * Retrofit implementará automáticamente esta interfaz
 */
interface ApiService {
    /**
     * Obtiene la lista completa de usuarios
     */
    @GET("users")
    suspend fun getUsers(): List<User>
}