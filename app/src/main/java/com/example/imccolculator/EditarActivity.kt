package com.example.imccolculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class EditarActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()
    private var idRegistro: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editar)

        // Ativa a setinha de voltar na barra superior
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // 1. Mapear as caixas de texto e TODOS os botões do XML (incluindo o novo)
        val editNome = findViewById<EditText>(R.id.editEditarNome)
        val editTelefone = findViewById<EditText>(R.id.editEditarTelefone)
        val editEndereco = findViewById<EditText>(R.id.editEditarEndereco)
        val editPeso = findViewById<EditText>(R.id.editEditarPeso)
        val editAltura = findViewById<EditText>(R.id.editEditarAltura)
        val btnSalvar = findViewById<Button>(R.id.btnSalvarEdicao)
        val btnDeletar = findViewById<Button>(R.id.btnDeletarRegistro)
        val btnCancelar = findViewById<Button>(R.id.btnCancelarEdicao) // <- Conexão com o XML resolvida aqui!

        // 2. Recuperar os dados enviados pela HistoricoActivity
        idRegistro = intent.getStringExtra("ID_REGISTRO")
        editNome.setText(intent.getStringExtra("NOME_REGISTRO"))
        editTelefone.setText(intent.getStringExtra("TELEFONE_REGISTRO"))
        editEndereco.setText(intent.getStringExtra("ENDERECO_REGISTRO"))

        val peso = intent.getDoubleExtra("PESO_REGISTRO", 0.0)
        val altura = intent.getDoubleExtra("ALTURA_REGISTRO", 0.0)
        if (peso > 0) editPeso.setText(peso.toString())
        if (altura > 0) editAltura.setText(altura.toString())

        // 3. AÇÃO DO BOTÃO SALVAR (U - UPDATE)
        btnSalvar.setOnClickListener {
            val novoPeso = editPeso.text.toString().replace(",", ".").toDoubleOrNull()
            val novaAltura = editAltura.text.toString().replace(",", ".").toDoubleOrNull()

            if (idRegistro != null && novoPeso != null && novaAltura != null) {
                val novoImc = novoPeso / (novaAltura * novaAltura)
                val imcFormatado = String.format(java.util.Locale.US, "%.2f", novoImc).toDouble()

                val novaClassificacao = when {
                    novoImc < 18.5 -> "Abaixo do peso"
                    novoImc < 25.0 -> "Peso ideal"
                    novoImc < 30.0 -> "Sobrepeso"
                    else -> "Obesidade"
                }

                val atualizacao = mapOf(
                    "nome" to editNome.text.toString(),
                    "telefone" to editTelefone.text.toString(),
                    "endereco" to editEndereco.text.toString(),
                    "peso" to novoPeso,
                    "altura" to novaAltura,
                    "resultadoImc" to imcFormatado,
                    "classificacao" to novaClassificacao
                )

                db.collection("historico_imc").document(idRegistro!!)
                    .update(atualizacao)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Registro atualizado com sucesso!", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(this, "Erro ao atualizar: ${e.message}", Toast.LENGTH_SHORT).show()
                    }
            }
        }

        // 4. AÇÃO DO BOTÃO EXCLUIR (D - DELETE)
        btnDeletar.setOnClickListener {
            if (idRegistro != null) {
                db.collection("historico_imc").document(idRegistro!!)
                    .delete()
                    .addOnSuccessListener {
                        Toast.makeText(this, "Registro excluído do histórico!", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(this, "Erro ao excluir: ${e.message}", Toast.LENGTH_SHORT).show()
                    }
            }
        }

        // 5. AÇÃO DO BOTÃO CANCELAR (Faz o botão funcionar e fechar a tela)
        btnCancelar.setOnClickListener {
            finish() // Fecha a atividade e volta para a tela anterior
        }
    }

    // INTERCEPTA O CLIQUE NA SETA DA BARRA SUPERIOR
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}