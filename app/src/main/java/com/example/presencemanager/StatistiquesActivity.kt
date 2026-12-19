package com.example.presencemanager

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class StatistiquesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_statistiques)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.layoutStatistiques)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val vue = findViewById<ProgressionView>(R.id.progressionView)
        var valeur = vue.getProgressionValeur()

        findViewById<Button>(R.id.btnPlus).setOnClickListener {
            valeur = (valeur + 10).coerceAtMost(100)
            vue.setProgressionValeur(valeur)
        }

        findViewById<Button>(R.id.btnMoins).setOnClickListener {
            valeur = (valeur - 10).coerceAtLeast(0)
            vue.setProgressionValeur(valeur)
        }
    }
}
