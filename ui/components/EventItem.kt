package com.example.kaktus.ui.components // Modifica con il tuo package

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kaktus.model.Event // Assicurati di importare il tuo modello Event
import java.text.SimpleDateFormat
import java.util.*

// Definiamo i tuoi colori qui per comodità (idealmente vanno in Color.kt)
val KaktusGreen = Color(0xFF59A155)
val KaktusBeige = Color(0xFFF2E8CF)
val KaktusTextDark = Color(0xFF2E3B2E) // Un verde molto scuro per il testo piccolo

@Composable
fun EventItem(
    event: Event,
    onClick: () -> Unit // Funzione che verrà chiamata quando clicchi la card
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp) // Spazio esterno
            .clickable { onClick() }, // Rende la card cliccabile
        colors = CardDefaults.cardColors(
            containerColor = KaktusBeige // Sfondo Beige
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp) // Spazio interno
        ) {
            // 1. Titolo dell'evento
            Text(
                text = event.title,
                style = MaterialTheme.typography.titleLarge,
                color = KaktusGreen,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 2. Riga Data e Ora
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = "Data",
                    tint = KaktusGreen,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = formatEventDate(event.date),
                    color = KaktusTextDark,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // 3. Riga Luogo (Location)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Place,
                    contentDescription = "Luogo",
                    tint = KaktusGreen,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = event.locationName,
                    color = KaktusTextDark,
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 4. Rating (Stellina + Media)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End // Allinea a destra
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Rating",
                    tint = Color(0xFFD67D55), // Colore Terracotta/Arancio per la stella
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = String.format("%.1f (%d voti)", event.averageRating, event.ratingCount),
                    style = MaterialTheme.typography.labelMedium,
                    color = KaktusTextDark
                )
            }
        }
    }
}

// Funzione helper per formattare la data (es. "25 Nov, 2024")
fun formatEventDate(timestamp: Long): String {
    val sdf = SimpleDateFormat("dd MMM, yyyy - HH:mm", Locale.getDefault())
    return sdf.format(Date(timestamp))
}

// --- PREVIEW ---
// Questo serve per vedere l'anteprima in Android Studio senza avviare l'app
@Preview(showBackground = true)
@Composable
fun EventItemPreview() {
    val sampleEvent = Event(
        title = "Festival del Cactus",
        locationName = "Parque Santa Catalina",
        date = System.currentTimeMillis(),
        ratingSum = 9,
        ratingCount = 2 // Media 4.5
    )

    // Mostriamo la card su sfondo bianco
    MaterialTheme {
        EventItem(event = sampleEvent, onClick = {})
    }
}