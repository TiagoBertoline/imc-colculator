package com.example.imccolculator

data class RegistroIMC(
    var id: String = "",
    val nome: String = "",       // Novo campo
    val telefone: String = "",   // Novo campo
    val endereco: String = "",   // Novo campo
    val peso: Double = 0.0,
    val altura: Double = 0.0,
    val resultadoImc: Double = 0.0,
    val classificacao: String = "",
    val dataHora: Long = System.currentTimeMillis()
)