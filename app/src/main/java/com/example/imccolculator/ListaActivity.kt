package com.example.imccolculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
class ListaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val rvDicas = findViewById<RecyclerView>(R.id.rvDicas)

        // 1. MAPEIA O NOVO BOTÃO DO XML
        val btnIrParaHistorico = findViewById<Button>(R.id.btnIrParaHistorico)

        // 2. PEGAR O STATUS ENVIADO PELA MAIN ACTIVITY
        val statusRecebido = intent.getStringExtra("meu_status")

        // 3. CRIAR A LISTA BASEADA NO STATUS COM DICAS DE ALIMENTAÇÃO
        val listaDeDicas = when (statusRecebido) {
            "Abaixo do peso" -> listOf(
                DicaSaude(1, "O que comer:", "Arroz, feijão, batata-doce, abacate, ovos e carnes magras."),
                DicaSaude(2, "Nutrição", "Aumente a ingestão de proteínas e gorduras boas."),
                DicaSaude(3, "Exercício", "Foque em musculação para ganhar massa magra."),
                DicaSaude(4, "Frequência", "Não pule refeições, tente comer a cada 3 horas.")
            )
            "Peso ideal" -> listOf(
                DicaSaude(1, "O que comer:", "Mantenha o prato colorido com saladas, grãos integrais e frutas."),
                DicaSaude(2, "Manutenção", "Sua saúde está ótima! Continue assim."),
                DicaSaude(3, "Hidratação", "Beba água regularmente para manter o metabolismo."),
                DicaSaude(4, "Equilíbrio", "Varie as fontes de proteína (peixes, frango e leguminosas).")
            )
            "Sobrepeso" -> listOf(
                DicaSaude(1, "O que comer:", "Folhas verdes, legumes cozidos, frutas com casca e cereais integrais."),
                DicaSaude(2, "Alimentação", "Reduza o consumo de açúcares, frituras e farinha branca."),
                DicaSaude(3, "Atividade Física", "Comece com 30 min de caminhada diária."),
                DicaSaude(4, "Fibras", "Coma aveia e chia para ajudar na saciedade.")
            )
            "Obesidade" -> listOf(
                DicaSaude(1, "O que comer:", "Priorize alimentos naturais, evitando processados e embutidos."),
                DicaSaude(2, "Acompanhamento", "Consulte um nutricionista para um plano seguro."),
                DicaSaude(3, "Cárdio", "Atividades de baixo impacto, como natação, são ótimas."),
                DicaSaude(4, "Meta Realista", "Troque refrigerantes por sucos naturais ou água com limão.")
            )
            else -> listOf(
                DicaSaude(1, "Aviso", "Calcule seu IMC para receber dicas personalizadas.")
            )
        }

        // 4. CONFIGURAR O RECYCLERVIEW
        rvDicas.layoutManager = LinearLayoutManager(this)
        rvDicas.adapter = DicasAdapter(listaDeDicas)

        // 5. NOVO: FAZ O BOTÃO ABRIR A TELA DE HISTÓRICO AO SER CLICADO
        btnIrParaHistorico.setOnClickListener {
            val intent = Intent(this, HistoricoActivity::class.java)
            startActivity(intent)
        }
    }
}