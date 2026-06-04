package com.example.cinemar

data class Pelicula (
    val id: Int,
    val titulo: String,
    val director: String,
    val año: Int,
    val sinopsis: String,
    val calificacion: Double,
    val urlImagen: String
)

