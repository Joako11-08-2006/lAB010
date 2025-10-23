package com.casas.semana10_servicios.data.model

/**
 * Modelo de datos que representa un Usuario
 * Se mapea directamente con el JSON de https://jsonplaceholder.typicode.com/users
 */

data class User(
    val id: Int,         // ID único del usuario
    val name: String,    // Nombre completo
    val username: String,// Nombre de usuario (extra)
    val email: String,   // Correo electrónico
    val phone: String,   // Número de teléfono
    val website: String  // Sitio web (extra)
)