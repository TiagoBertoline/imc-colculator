package com.example.imccolculator

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HistoricoAdapter(
    private val lista: List<RegistroIMC>,
    private val onItemClick: (RegistroIMC) -> Unit // EVENTO DE CLIQUE NOVO
) : RecyclerView.Adapter<HistoricoAdapter.HistoricoViewHolder>() {

    class HistoricoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvItemImc: TextView = itemView.findViewById(R.id.tvItemImc)
        val tvItemStatus: TextView = itemView.findViewById(R.id.tvItemStatus)
        val tvItemDetalhes: TextView = itemView.findViewById(R.id.tvItemDetalhes)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoricoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_historico, parent, false)
        return HistoricoViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistoricoViewHolder, position: Int) {
        val registro = lista[position]

        val nomeExibir = if (!registro.nome.isNullOrEmpty()) "${registro.nome} - " else ""
        holder.tvItemImc.text = "${nomeExibir}IMC: ${String.format("%.2f", registro.resultadoImc)}"
        holder.tvItemStatus.text = registro.classificacao ?: "Sem status"
        holder.tvItemDetalhes.text = "Peso: ${registro.peso}kg | Altura: ${registro.altura}m\nEnd: ${registro.endereco}"

        // Configura o clique no card inteiro
        holder.itemView.setOnClickListener {
            onItemClick(registro)
        }
    }

    override fun getItemCount(): Int = lista.size
}