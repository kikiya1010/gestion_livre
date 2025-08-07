package com.example.gestion_livre

data class Livre(
    val num: Int,
    var titre: String,
    var auteur: String,
    var annee: Int,
    var nombrePages: Int
) {
    fun calculerAge(): Int {
        val currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)
        return currentYear - annee
    }
}
