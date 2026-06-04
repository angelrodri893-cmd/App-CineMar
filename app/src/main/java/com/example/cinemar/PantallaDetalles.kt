package com.example.cinemar

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun PantallaDetalles (navController: NavController, viewModel: PeliculaViewModel, peliculaId: Int) {

    //Aqui se muestra la informacion detallada de la pelicula seleccionada
    val pelicula = viewModel.obtenerPeliculaPorId(peliculaId)

    if (pelicula != null) {
        //Mostrar detalles de la pelicula
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)){
            Text(text = pelicula.titulo, fontSize = 32.sp, fontWeight = FontWeight.Bold)
            Text(text = "Director: ${pelicula.director}", color = MaterialTheme.colorScheme.primary)

            Spacer(modifier = Modifier.padding(16.dp))

            Text(text = "Sinopsis: ", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Spacer(modifier = Modifier.padding(8.dp))
            Text(text = pelicula.sinopsis, style = MaterialTheme.typography.bodyLarge)

            Spacer(modifier = Modifier.padding(24.dp))

            Button(onClick = {navController.popBackStack()}){
                Text("Volver al Catalogo")
            }
        }
    } else {
        //Mostrar mensaje de error o pantalla de no encontrada
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text("Pelicula no encontrada", fontSize = 24.sp, color = MaterialTheme.colorScheme.error)
            Spacer(modifier = Modifier.padding(16.dp))
            Button(
                onClick = { navController.popBackStack() }
            ) {
                Text("Volver")
            }
        }
    }
}