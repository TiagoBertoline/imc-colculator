package com.example.imccolculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalheActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detathe)

        val tvTitulo = findViewById<TextView>(R.id.tvTituloDetalhe)
        val tvDescricao = findViewById<TextView>(R.id.tvDescricaoDetalhe)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        // Recebe os dados que a lista enviou
        val titulo = intent.getStringExtra("DICA_TITULO")
        val descricao = intent.getStringExtra("DICA_DESC")

        tvTitulo.text = titulo
        tvDescricao.text = descricao

        btnVoltar.setOnClickListener {
            finish() // Volta para a tela anterior
        }
    }
}