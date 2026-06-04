package com.example.cinemar

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButtonDefaults.elevation
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController

@Composable
fun PantallaCatalogo (navController: NavController, viewModel: PeliculaViewModel) {
    // Usamos viewModel.peliculas para mostrar la lista de peliculas en el catalogo.

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text ("Catalogo CineMar", fontSize = 28.sp, fontWeight = FontWeight.Bold)

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp), //espacio entre items
        ) {
            items(viewModel.peliculas) { pelicula ->
                ItemPelicula(pelicula = pelicula, navController = navController)
            }
        }
    }
}

@Composable
fun ItemPelicula(pelicula: Pelicula, navController: NavController) {
    //Aqui se muestra cada pelicula en el catalogo, con su titulo y director. Al hacer click, navegamos a los detalles de la pelicula.

    Card(
        modifier = Modifier
            .fillMaxWidth()
            //Hacemos que la pelicula sea cliqueable
            .clickable {
                //Navegamos a la pantalla de detalles, pasando el id de la pelicula como argumento.
                //detalles/1
                navController.navigate("detalles/${pelicula.id}") },

        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)

    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(pelicula.titulo, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Director: ${pelicula.director}", style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "calificacion: ${pelicula.calificacion}, | Año: ${pelicula.año}",
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.SemiBold
            )
        }

    }
}


@Preview(showBackground = true)
@Composable
fun PreviewItemPelicula() {
    val navController = rememberNavController()
    val peliculaPrueba = Pelicula(
        id = 1,
        titulo = "Interstellar",
        director = "Christopher Nolan",
        año = 2014,
        sinopsis = "Un equipo de exploradores viaja a través de un agujero de gusano.",
        calificacion = 8.6,
        urlImagen = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSuAe0MsdHoz8PuPFMgIA3Q4pIQQ8qus44JNg&s"
    )

    MaterialTheme {
        ItemPelicula(
            pelicula = peliculaPrueba,
            navController = navController
        )
    }
}