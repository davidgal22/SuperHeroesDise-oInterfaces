package com.example.superheroesdesarrollointerfaces

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CardPage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_card_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val superheroes = intent.getSerializableExtra("sh") as Superheroes
        findViewById<ImageView>(R.id.acpIvFoto).setImageResource(superheroes.idFoto)
        findViewById<TextView>(R.id.acpTvNombre).text = superheroes.idNombre
        findViewById<TextView>(R.id.acpTvSlug).text = superheroes.idSlug

    }
}