package com.example.cinemar

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class PeliculaViewModel : ViewModel(){

    //1. Lista privada: mutableStateListOf avisa a Compose cuando hay cambios.
    //private se declara con guin bajo para indicar que es una variable privada y que no expone directamente a la interfaz.
    private val _peliculas = mutableStateListOf(
        Pelicula(1, "Inception", "Christopher Nolan", 2010, "Un ladrón roba secretos a través de los sueños.", 8.8, ""),
        Pelicula(2, "Interstellar", "Christopher Nolan", 2014, "Exploradores viajan a través de un agujero de gusano.", 8.6, ""),
        Pelicula(3, "The Matrix", "Wachowskis", 1999, "Un hacker descubre la verdadera naturaleza de su realidad.", 8.7, ""),
        Pelicula(4, "El Padrino", "Francis Ford Coppola", 1972, "Dinastía del crimen organizado transfiere el control.", 9.2, "")
    )

    //2. Lista pública: (solo lectura) expuesta a la inerfaz grafica.
    val peliculas: List<Pelicula> = _peliculas

    //3. Funcion auxiliar para buscar una pelicula cuando vayamos a los detalles.
    fun obtenerPeliculaPorId(id: Int): Pelicula? {

        // find busca en la lista el primer elemento que cumpla la condición (id coincida) y lo devuelve, o null si no encuentra ninguno.
        return _peliculas.find { it.id == id }
    }
}