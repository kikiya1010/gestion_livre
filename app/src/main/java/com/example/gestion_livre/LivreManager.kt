package com.example.gestion_livre

class LivreManager {
    private val livres = mutableListOf<Livre>()

    fun ajouterLivre(livre: Livre) {
        livres.add(livre)
    }

    fun rechercherLivre(parTitre: String? = null, parAuteur: String? = null, parAnnee: Int? = null): List<Livre> {
        return livres.filter { livre ->
            (parTitre == null || livre.titre.contains(parTitre, ignoreCase = true)) &&
                    (parAuteur == null || livre.auteur.contains(parAuteur, ignoreCase = true)) &&
                    (parAnnee == null || livre.annee == parAnnee)
        }
    }

    fun modifierLivre(num: Int, nouveauTitre: String, nouvelAuteur: String, nouvelleAnnee: Int, nouveauNombrePages: Int): Boolean {
        val livre = livres.find { it.num == num }
        return if (livre != null) {
            livre.titre = nouveauTitre
            livre.auteur = nouvelAuteur
            livre.annee = nouvelleAnnee
            livre.nombrePages = nouveauNombrePages
            true
        } else {
            false
        }
    }

    fun supprimerLivre(num: Int): Boolean {
        return livres.removeIf { it.num == num }
    }
}
