package com.example.gestion_livre

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.gestion_livre.R
import com.example.gestion_livre.Livre
import com.example.gestion_livre.LivreManager

class MainActivity : AppCompatActivity() {

    private lateinit var livreManager: LivreManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialisation du LivreManager
        livreManager = LivreManager()

        // Référence aux composants de l'interface utilisateur
        val numLivre = findViewById<EditText>(R.id.numLivre)
        val titreLivre = findViewById<EditText>(R.id.titreLivre)
        val auteurLivre = findViewById<EditText>(R.id.auteurLivre)
        val anneeLivre = findViewById<EditText>(R.id.anneeLivre)
        val pagesLivre = findViewById<EditText>(R.id.pagesLivre)
        val btnSauvegarder = findViewById<Button>(R.id.btnSauvegarder)
        val ageLivre = findViewById<TextView>(R.id.ageLivre)
        val rechercheLivre = findViewById<EditText>(R.id.rechercheLivre)
        val btnGo = findViewById<Button>(R.id.btnGo)
        val resultatRecherche = findViewById<TextView>(R.id.resultatRecherche)
        val radioGroupRecherche = findViewById<RadioGroup>(R.id.radioGroupRecherche)
        val btnModifier = findViewById<Button>(R.id.btnModifier)
        val btnSupprimer = findViewById<Button>(R.id.btnSupprimer)

        // Sauvegarder un livre
        btnSauvegarder.setOnClickListener {
            val num = numLivre.text.toString().toIntOrNull()
            val titre = titreLivre.text.toString()
            val auteur = auteurLivre.text.toString()
            val annee = anneeLivre.text.toString().toIntOrNull()
            val nombrePages = pagesLivre.text.toString().toIntOrNull()

            if (num != null && annee != null && nombrePages != null) {
                val livre = Livre(num, titre, auteur, annee, nombrePages)
                livreManager.ajouterLivre(livre)
                ageLivre.text = "Age du livre : ${livre.calculerAge()} ans"
                Toast.makeText(this, "Livre ajouté avec succès", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Veuillez remplir tous les champs correctement", Toast.LENGTH_SHORT).show()
            }
        }

        // Rechercher un livre
        btnGo.setOnClickListener {
            val recherche = rechercheLivre.text.toString()
            val checkedRadioButtonId = radioGroupRecherche.checkedRadioButtonId
            val resultats = when (checkedRadioButtonId) {
                R.id.radioTitre -> livreManager.rechercherLivre(parTitre = recherche)
                R.id.radioAuteur -> livreManager.rechercherLivre(parAuteur = recherche)
                R.id.radioAnnee -> recherche.toIntOrNull()?.let { livreManager.rechercherLivre(parAnnee = it) } ?: emptyList()
                else -> emptyList()
            }

            if (resultats.isNotEmpty()) {
                // Afficher toutes les informations du livre dans la zone de résultat
                resultatRecherche.text = resultats.joinToString("\n") { livre ->
                    "Num: ${livre.num}\nTitre: ${livre.titre}\nAuteur: ${livre.auteur}\nAnnée: ${livre.annee}\nNombre de pages: ${livre.nombrePages}\n---"
                }
            } else {
                resultatRecherche.text = "Aucun résultat trouvé"
            }
        }

        // Modifier un livre
        btnModifier.setOnClickListener {
            val num = numLivre.text.toString().toIntOrNull()
            val titre = titreLivre.text.toString()
            val auteur = auteurLivre.text.toString()
            val annee = anneeLivre.text.toString().toIntOrNull()
            val nombrePages = pagesLivre.text.toString().toIntOrNull()

            if (num != null && annee != null && nombrePages != null) {
                val success = livreManager.modifierLivre(num, titre, auteur, annee, nombrePages)
                if (success) {
                    Toast.makeText(this, "Livre modifié avec succès", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Livre introuvable", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Veuillez remplir tous les champs correctement", Toast.LENGTH_SHORT).show()
            }
        }

        // Supprimer un livre
        btnSupprimer.setOnClickListener {
            val num = numLivre.text.toString().toIntOrNull()
            if (num != null) {
                val success = livreManager.supprimerLivre(num)
                if (success) {
                    Toast.makeText(this, "Livre supprimé avec succès", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Livre introuvable", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Veuillez entrer un numéro valide", Toast.LENGTH_SHORT).show()
            }
        }
    }
}