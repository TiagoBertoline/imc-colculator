package com.example.imccolculator

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DicasAdapter(private val listaDicas: List<DicaSaude>) :
    RecyclerView.Adapter<DicasAdapter.DicaViewHolder>() {

    class DicaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtDica: TextView = view.findViewById(R.id.txtDica)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DicaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dicas, parent, false)
        return DicaViewHolder(view)
    }

    override fun onBindViewHolder(holder: DicaViewHolder, position: Int) {
        val dica = listaDicas[position]

        // Exibe apenas o título na lista para ficar mais limpo
        holder.txtDica.text = dica.titulo

        // Configura o clique para abrir a tela de detalhes
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetalheActivity::class.java)

            // Envia os dados para a DetalheActivity
            intent.putExtra("DICA_TITULO", dica.titulo)
            intent.putExtra("DICA_DESC", dica.descricao)

            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = listaDicas.size
}