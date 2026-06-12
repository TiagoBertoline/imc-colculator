package com.example.imccolculator

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {

    // 1. Instância do banco de dados do Firestore
    private val db = FirebaseFirestore.getInstance()
    private val imcCollection = db.collection("historico_imc")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun calcularImc(view: View) {
        val textResultado = findViewById<TextView>(R.id.textResultado)
        val editPeso = findViewById<EditText>(R.id.editPeso)
        val editAltura = findViewById<EditText>(R.id.editAltura)

        // Buscando os novos campos da tela
        val editNome = findViewById<EditText>(R.id.editNome)
        val editTelefone = findViewById<EditText>(R.id.editTelefone)
        val editEndereco = findViewById<EditText>(R.id.editEndereco)

        val pesoString = editPeso.text.toString()
        val alturaString = editAltura.text.toString()
        val nomeString = editNome.text.toString()
        val telefoneString = editTelefone.text.toString()
        val enderecoString = editEndereco.text.toString()

        if (pesoString.isEmpty()) {
            editPeso.error = "Campo obrigatório"
        } else if (alturaString.isEmpty()) {
            editAltura.error = "Campo obrigatório"
        } else {
            try {
                val pesoConvertido = pesoString.replace(",", ".").toDouble()
                val alturaConvertido = alturaString.replace(",", ".").toDouble()

                val resultadoImc = pesoConvertido / (alturaConvertido * alturaConvertido)
                val imcFormatado = String.format(java.util.Locale.US, "%.2f", resultadoImc)
                val imcDouble = imcFormatado.toDouble() // Transforma de volta para número para salvar no banco

                val classificacao = when {
                    resultadoImc < 18.5 -> "Abaixo do peso"
                    resultadoImc < 25.0 -> "Peso ideal"
                    resultadoImc < 30.0 -> "Sobrepeso"
                    else -> "Obesidade"
                }

                // Mostra o texto na tela da calculadora
                textResultado.text = "IMC: $imcFormatado\nStatus: $classificacao"

                // 2. Chama a função que salva todos os dados no Firebase
                salvarNoFirebase(
                    nome = nomeString,
                    telefone = telefoneString,
                    endereco = enderecoString,
                    peso = pesoConvertido,
                    altura = alturaConvertido,
                    imc = imcDouble,
                    classificacao = classificacao
                )

                // Envia para a lista após 3 segundos
                textResultado.postDelayed({
                    val intent = Intent(this, ListaActivity::class.java)
                    // Coloca o resultado no "bilhete" (Intent)
                    intent.putExtra("meu_status", classificacao)
                    startActivity(intent)
                }, 3000)

            } catch (e: Exception) {
                textResultado.text = "Erro ao calcular."
            }
        }
    }

    // 3. Função dedicada a salvar os dados na nuvem
    private fun salvarNoFirebase(
        nome: String,
        telefone: String,
        endereco: String,
        peso: Double,
        altura: Double,
        imc: Double,
        classificacao: String
    ) {
        val novoDocumento = imcCollection.document()

        val registro = RegistroIMC(
            id = novoDocumento.id,
            nome = nome,
            telefone = telefone,
            endereco = endereco,
            peso = peso,
            altura = altura,
            resultadoImc = imc,
            classificacao = classificacao
        )

        novoDocumento.set(registro)
            .addOnSuccessListener {
                Toast.makeText(this, "Dados salvos com sucesso no Firebase!", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Erro ao salvar: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}