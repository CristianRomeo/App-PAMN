package com.example.kaktus.ui.screens // O il tuo package

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kaktus.model.Event
import com.example.kaktus.ui.components.EventItem
import com.example.kaktus.ui.components.KaktusGreen // Assicurati che i colori siano visibili o ridefiniscili qui

// Ridefinisco i colori qui per sicurezza se non hai un file Color.kt condiviso
val KaktusGreenColor = Color(0xFF59A155)
val KaktusBeigeColor = Color(0xFFF2E8CF)

@OptIn(ExperimentalMaterial3Api::class) // Necessario per la TopAppBar
@Composable
fun HomeScreen(
    onEventClick: (String) -> Unit, // Callback: passa l'ID dell'evento cliccato
    onAddEventClick: () -> Unit     // Callback: quando si preme il tasto +
) {
    // --- DATI FINTI (MOCK) PER IL TEST ---
    // Usiamo 'remember' così la lista non viene ricreata a ogni refresh grafico
    val fakeEvents = remember {
        listOf(
            Event(
                id = "1",
                title = "Concerto Jazz al Tramonto",
                locationName = "Muelle Deportivo, Las Palmas",
                date = System.currentTimeMillis() + 86400000, // Domani
                ratingSum = 20, ratingCount = 4 // Media 5.0
            ),
            Event(
                id = "2",
                title = "Escursione Roque Nublo",
                locationName = "Parcheggio Roque Nublo",
                date = System.currentTimeMillis() + 172800000, // Dopodomani
                ratingSum = 15, ratingCount = 4 // Media 3.75
            ),
            Event(
                id = "3",
                title = "Tapas Night Vegueta",
                locationName = "Calle Mendizábal",
                date = System.currentTimeMillis(), // Oggi
                ratingSum = 8, ratingCount = 2 // Media 4.0
            ),
            Event(
                id = "4",
                title = "Corso di Surf Principianti",
                locationName = "La Cicer, Las Canteras",
                date = System.currentTimeMillis() + 400000000,
                ratingSum = 50, ratingCount = 10 // Media 5.0
            )
        )
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Kaktus",
                        fontWeight = FontWeight.Bold,
                        color = Color.White // Testo bianco su sfondo verde
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = KaktusGreenColor
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onAddEventClick() },
                containerColor = KaktusGreenColor,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Aggiungi Evento")
            }
        }
    ) { innerPadding ->
        // innerPadding è lo spazio che Scaffold lascia per non coprire il contenuto con la barra

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color.White), // Sfondo della lista (dietro le card beige)
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(fakeEvents) { event ->
                EventItem(
                    event = event,
                    onClick = { onEventClick(event.id) }
                )
            }
        }
    }
}

// --- PREVIEW ---
@Preview
@Composable
fun HomeScreenPreview() {
    HomeScreen(onEventClick = {}, onAddEventClick = {})
}