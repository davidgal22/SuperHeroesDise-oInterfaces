package com.example.superheroesdesarrollointerfaces

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/*Creamos una clase adaptador que comunique las tarjetas en el RecyclerView. Para rellenar el RecyclerView, creamos un Arraylista que se irá rellanado conlos datos
de cada uno de los elementos que necesitamos. También es necesario pasarle el contexto de la actividad. Esta clase heredará de la clase RecyclerView.Adapter que define
 el comportamiento de una clase adaptador que sea capaz de comunicar cada uno de los elementos de la lista con el RecyclerView para visualizar en forma de lista todos los elementos de la misma
 */
class AdaptadorSuperheroes(
    private var lista: ArrayList<Superheroes>,
    private var contexto: Context
) :
    RecyclerView.Adapter<AdaptadorSuperheroes.ViewHolder>() {
    //Clase auxiliar que rellena cada tarjeta con los correspondiente datos
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(parent.context).inflate(R.layout.lista_superheroes, parent, false),
            contexto
        )
    }

    //detectar el pulsamiento de la pantalla
    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(lista[position])
    }

    //devolver numero de elementos de la lista
    override fun getItemCount(): Int {
        return lista.size
    }

    /* Clase auxiliar que rellena cada tarjeta con los correstpondientes datos

     */
    class ViewHolder(var vista: View, var contexto: Context) : RecyclerView.ViewHolder(vista) {
        //Rellenar datos
        fun bind(superheroes: Superheroes) {
            vista.findViewById<ImageView>(R.id.lsIvFoto).setImageResource(superheroes.idFoto)
            vista.findViewById<TextView>(R.id.lsTvNombre).setText(superheroes.idNombre)
            vista.findViewById<TextView>(R.id.lsLvSlug).setText(superheroes.idSlug)

            vista.setOnClickListener{
                contexto.startActivity(Intent(contexto, CardPage::class.java).putExtra("sh",
                    superheroes))
        }

    }
    }
}

