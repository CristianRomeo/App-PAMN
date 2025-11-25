package com.example.kaktus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.kaktus.ui.screens.EventDetailScreen
import com.example.kaktus.ui.screens.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Qui avvolgiamo tutto nel tema base di Material3
            MaterialTheme {
                KaktusAppNavigation()
            }
        }
    }
}

@Composable
fun KaktusAppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {

        // 1. HOME
        composable("home") {
            HomeScreen(
                onEventClick = { eventId -> navController.navigate("detail/$eventId") },
                onAddEventClick = {
                    // ORA FUNZIONA: Va alla schermata di aggiunta
                    navController.navigate("add_event")
                }
            )
        }

        // 2. DETTAGLIO
        composable(
            route = "detail/{eventId}",
            arguments = listOf(navArgument("eventId") { type = NavType.StringType })
        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("eventId") ?: ""
            EventDetailScreen(
                eventId = eventId,
                onBackClick = { navController.popBackStack() }
            )
        }

        // 3. NUOVA ROTTA: AGGIUNGI EVENTO
        composable("add_event") {
            AddEventScreen(
                onBackClick = { navController.popBackStack() },
                onSaveClick = { newEvent ->
                    // QUI IN FUTURO SALVEREMO SU FIREBASE
                    println("Evento salvato: ${newEvent.title} a ${newEvent.locationName}")

                    // Per ora torniamo semplicemente indietro
                    navController.popBackStack()
                }
            )
        }
    }
}