package com.example.cinemar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cinemar.ui.theme.CineMarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CineMarTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CineMarApp(
                )
            }
        }
    }
}

@Composable
fun CineMarApp() {

    //Creamos el motor de navegacion.
    val navController = rememberNavController()

    //Instanciamos el ViewModel para manejar el estado de las peliculas.
    val peliculasViewModel: PeliculaViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "catalogo"
    ) {
        //Ruta 1:
        composable("catalogo") {
            PantallaCatalogo(navController = navController, viewModel = peliculasViewModel)
        }

        //Ruta 2:
        composable(detalles / { id }) { backStackEntry ->

            //Obtenemos el id de la pelicula desde los argumentos de la ruta.
            val idString = backStackEntry.arguments?.getString("id")

            //
            val peliculaId = idString?.toIntOrNull() ?: 0

            //
            PantallaDetalles(
                navController = navController,
                viewModel = peliculasViewModel,
                peliculaId = peliculaId
            )

        }
    }
}