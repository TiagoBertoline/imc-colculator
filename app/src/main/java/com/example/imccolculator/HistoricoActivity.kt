package com.example.imccolculator

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class HistoricoActivity : AppCompatActivity() {

    private lateinit var rvHistorico: RecyclerView
    private lateinit var adapter: HistoricoAdapter
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historico)

        // 1. Mapeia a lista do XML
        rvHistorico = findViewById(R.id.rvHistorico)
        rvHistorico.layoutManager = LinearLayoutManager(this)
    }

    // ESTE MÉTODO VAI RODAR SEMPRE QUE VOCÊ VOLTAR PARA ESSA TELA
    override fun onResume() {
        super.onResume()
        // Recarrega os dados do Firebase automaticamente para atualizar a lista
        carregarHistoricoDoFirebase()
    }

    private fun carregarHistoricoDoFirebase() {
        db.collection("historico_imc")
            .get()
            .addOnSuccessListener { result ->
                val listaRegistros = mutableListOf<RegistroIMC>()

                for (document in result) {
                    val registro = document.toObject(RegistroIMC::class.java)
                    listaRegistros.add(registro)
                }

                // 3. Configura o Adapter passando a lista e a ação de clique
                adapter = HistoricoAdapter(listaRegistros) { registroClicado ->
                    // AÇÃO DE CLIQUE: Abre a tela de edição levando as informações
                    val intent = Intent(this, EditarActivity::class.java)
                    intent.putExtra("ID_REGISTRO", registroClicado.id)
                    intent.putExtra("NOME_REGISTRO", registroClicado.nome)
                    intent.putExtra("TELEFONE_REGISTRO", registroClicado.telefone)
                    intent.putExtra("ENDERECO_REGISTRO", registroClicado.endereco)
                    intent.putExtra("PESO_REGISTRO", registroClicado.peso)
                    intent.putExtra("ALTURA_REGISTRO", registroClicado.altura)
                    startActivity(intent)
                }

                rvHistorico.adapter = adapter
            }
            .addOnFailureListener { exception ->
                Toast.makeText(this, "Erro ao carregar dados: ${exception.message}", Toast.LENGTH_SHORT).show()
            }
    }
}