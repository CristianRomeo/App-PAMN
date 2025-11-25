package com.example.kaktus.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import com.example.kaktus.model.Event
import java.text.SimpleDateFormat
import java.util.*

// Colori (riprendiamo i soliti)
val KaktusGreen = Color(0xFF59A155)
val KaktusBeige = Color(0xFFF2E8CF)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEventScreen(
    onBackClick: () -> Unit,
    onSaveClick: (Event) -> Unit // Restituisce l'evento creato alla logica principale
) {
    // --- STATO DEL FORM (Le variabili che contengono ciò che scrivi) ---
    var title by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var ticketUrl by remember { mutableStateOf("") }

    // Gestione Data
    var selectedDateMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var showDatePicker by remember { mutableStateOf(false) }

    // Formatter per mostrare la data nel campo di testo
    val dateFormatter = remember { SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nuovo Evento") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Indietro")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = KaktusBeige)
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()) // Per scorrere se la tastiera copre i campi
        ) {
            Text(
                text = "Inserisci i dettagli",
                style = MaterialTheme.typography.titleLarge,
                color = KaktusGreen,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 1. CAMPO TITOLO
            KaktusTextField(
                value = title,
                onValueChange = { title = it },
                label = "Titolo Evento"
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 2. CAMPO LUOGO
            KaktusTextField(
                value = location,
                onValueChange = { location = it },
                label = "Luogo (es. Plaza de España)"
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 3. CAMPO DATA (speciale: apre il calendario)
            OutlinedTextField(
                value = dateFormatter.format(Date(selectedDateMillis)),
                onValueChange = { },
                label = { Text("Data") },
                readOnly = true, // Non si può scrivere a mano, si deve usare il calendario
                trailingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                modifier = Modifier
                    .fillMaxWidth()
                    // Questo interactionSource serve a capire quando clicchi sul campo
                    .clickable { showDatePicker = true },
                enabled = false, // Disabilita input tastiera ma manteniamo il click sul modifier
                colors = OutlinedTextFieldDefaults.colors(
                    disabledTextColor = Color.Black,
                    disabledBorderColor = Color.Gray,
                    disabledLabelColor = KaktusGreen
                )
            )
            // Trucco per rendere cliccabile il campo disabilitato
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .offset(y = (-56).dp) // Sovrappone un box invisibile sopra il campo data
                    .clickable { showDatePicker = true }
            )

            Spacer(modifier = Modifier.height(0.dp)) // Reset offset spaziale

            // 4. CAMPO DESCRIZIONE
            KaktusTextField(
                value = description,
                onValueChange = { description = it },
                label = "Descrizione",
                singleLine = false,
                modifier = Modifier.height(120.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 5. CAMPO BIGLIETTI
            KaktusTextField(
                value = ticketUrl,
                onValueChange = { ticketUrl = it },
                label = "Link Biglietti (Opzionale)"
            )

            Spacer(modifier = Modifier.height(24.dp))

            // BOTTONE SALVA
            Button(
                onClick = {
                    // Creiamo l'oggetto Evento
                    val newEvent = Event(
                        title = title,
                        locationName = location,
                        description = description,
                        date = selectedDateMillis,
                        ticketUrl = ticketUrl,
                        ratingSum = 0,
                        ratingCount = 0
                    )
                    onSaveClick(newEvent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = KaktusGreen),
                shape = RoundedCornerShape(8.dp),
                // Il bottone è attivo solo se hai scritto titolo e luogo
                enabled = title.isNotEmpty() && location.isNotEmpty()
            ) {
                Text("Pubblica Evento", fontSize = 18.sp)
            }
        }
    }

    // --- IL DIALOGO DEL CALENDARIO ---
    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = selectedDateMillis)

        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        selectedDateMillis = it
                    }
                    showDatePicker = false
                }) {
                    Text("OK", color = KaktusGreen)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Annulla", color = KaktusGreen)
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

// Un componente personalizzato per non riscrivere lo stile ogni volta
@Composable
fun KaktusTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    singleLine: Boolean = true,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier.fillMaxWidth(),
        singleLine = singleLine,
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Sentences,
            imeAction = ImeAction.Next
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = KaktusGreen,
            focusedLabelColor = KaktusGreen,
            cursorColor = KaktusGreen
        )
    )
}