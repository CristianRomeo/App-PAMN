package com.example.kaktus.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kaktus.model.Event
import com.example.kaktus.ui.components.formatEventDate // Assicurati che questa funzione sia accessibile o ricopiala qui

// Colori locali
val KaktusGreen = Color(0xFF59A155)
val KaktusBeige = Color(0xFFF2E8CF)
val KaktusTerracotta = Color(0xFFD67D55)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventDetailScreen(
    eventId: String, // Riceviamo l'ID (per ora useremo un dato finto)
    onBackClick: () -> Unit
) {
    // 1. Otteniamo il CONTEXT corrente (fondamentale per aprire Mappe/Browser)
    val context = LocalContext.current

    // 2. Dato FINTO per vedere la grafica (poi lo prenderemo dal Database)
    val event = remember {
        Event(
            id = eventId,
            title = "Concerto Jazz al Tramonto",
            description = "Unisciti a noi per una serata magica di jazz sotto le stelle. " +
                    "Saranno presenti artisti internazionali. Porta una coperta e goditi " +
                    "la musica con la vista sull'oceano. Ingresso libero previa prenotazione.",
            locationName = "Auditorio Alfredo Kraus, Las Palmas",
            date = System.currentTimeMillis(),
            ticketUrl = "https://www.google.com", // Link di prova
            ratingSum = 45,
            ratingCount = 10
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dettagli Evento") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Indietro")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = KaktusBeige
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()) // Permette di scorrere se il testo è lungo
                .padding(16.dp)
        ) {

            // TITOLO
            Text(
                text = event.title,
                style = MaterialTheme.typography.headlineMedium,
                color = KaktusGreen,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            // INFO ROW (Data e Luogo)
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Data
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.DateRange, contentDescription = null, tint = KaktusGreen)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = formatEventDate(event.date), fontWeight = FontWeight.Medium)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    // Luogo
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Place, contentDescription = null, tint = KaktusGreen)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = event.locationName, fontWeight = FontWeight.Medium)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // BOTTONI AZIONE (Mappa e Biglietti)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {

                // 1. BOTTONE MAPPA (Il cuore della tua richiesta)
                Button(
                    onClick = {
                        // Creiamo un URI che cerca il nome del luogo
                        val gmmIntentUri = Uri.parse("geo:0,0?q=${Uri.encode(event.locationName)}")
                        val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                        // Proviamo ad avviarlo
                        context.startActivity(mapIntent)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = KaktusGreen),
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(Icons.Default.Place, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Vedi Mappa")
                }

                // 2. BOTTONE COMPRA
                Button(
                    onClick = {
                        if (event.ticketUrl.isNotEmpty()) {
                            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(event.ticketUrl))
                            context.startActivity(browserIntent)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = KaktusTerracotta),
                    modifier = Modifier.weight(1f).padding(start = 8.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Biglietti")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // DESCRIZIONE
            Text(
                text = "Descrizione",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = KaktusGreen
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = event.description,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // RATING (Statico per ora)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Voto medio: ",
                    style = MaterialTheme.typography.titleMedium
                )
                Icon(Icons.Default.Star, contentDescription = null, tint = KaktusTerracotta)
                Text(
                    text = "${event.averageRating} / 5",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview
@Composable
fun EventDetailPreview() {
    EventDetailScreen(eventId = "1", onBackClick = {})
}