package com.example.superheroesdesarrollointerfaces

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main1)

        findViewById<RecyclerView>(R.id.amRvSuperheroes).layoutManager = LinearLayoutManager(this)
        findViewById<RecyclerView>(R.id.amRvSuperheroes).adapter = AdaptadorSuperheroes(rellenarDatos(),this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun rellenarDatos(): ArrayList<Superheroes>{
        var lista = ArrayList<Superheroes>()
        lista.add(Superheroes(R.drawable.b,"Clark Kent","Superman"))
        lista.add(Superheroes(R.drawable.a,"caballero ","negro"))

    return lista
    }
}