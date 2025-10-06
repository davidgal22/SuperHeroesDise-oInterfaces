package com.example.superheroesdesarrollointerfaces

import android.content.Context
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

/*Creamos una clase adaptador que comunique las tarjetas en el RecyclerView. Para rellenar el RecyclerView, creamos un Arraylista que se irá rellanado conlos datos
de cada uno de los elementos que necesitamos. También es necesario pasarle el contexto de la actividad. Esta clase heredará de la clase RecyclerView.Adapter que define
 el comportamiento de una clase adaptador que sea capaz de comunicar cada uno de los elementos de la lista con el RecyclerView para visualizar en forma de lista todos los elementos de la misma
 */
class AdaptadorSuperheroes(private var lista: ArrayList<Superheroes>,private var contexto: Context):
    RecyclerView.Adapter<AdaptadorSuperheroes.ViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        TODO("Not yet implemented")
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        TODO("Not yet implemented")
    }

    override fun getItemCount(): Int {
        TODO("Not yet implemented")
    }

    /* Clase auxiliar que rellena cada tarjeta con los correstpondientes datos

     */
class ViewHolder(var vista: View, context: Context): RecyclerView.ViewHolder(vista){

}
}