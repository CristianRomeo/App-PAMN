package com.example.kaktus.model // Assicurati che il package sia corretto

import com.google.firebase.firestore.DocumentId

/**
 * Data class che rappresenta un evento nell'app Kaktus.
 */
data class Event(
    // @DocumentId dice a Firestore di mettere qui l'ID univoco del documento automaticamente
    @DocumentId
    val id: String = "",

    val title: String = "",
    val description: String = "",

    // Usiamo Long per la data (millisecondi). È più facile da salvare e convertire in formati leggibili
    val date: Long = System.currentTimeMillis(),

    // Qui salveremo "Plaza de Santa Ana", "Auditorio", etc.
    val locationName: String = "",

    // Link esterno per comprare i biglietti (opzionale)
    val ticketUrl: String = "",

    // L'ID dell'utente che ha creato l'evento (utile per sicurezza e modifiche)
    val creatorId: String = "",

    // Per il sistema di votazione (Rating)
    val ratingSum: Int = 0,    // Somma totale di tutte le stelle ricevute
    val ratingCount: Int = 0   // Numero totale di persone che hanno votato
) {

    // Proprietà calcolata: ci restituisce la media (es. 4.5) senza doverla salvare nel DB
    val averageRating: Float
        get() {
            return if (ratingCount > 0) {
                ratingSum.toFloat() / ratingCount
            } else {
                0f
            }
        }
}