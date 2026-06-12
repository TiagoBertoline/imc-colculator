# IMC colculator 📱

 **IMC colculator** é um aplicativo mobile desenvolvido para a FATEC Araras. Este projeto nasceu inicialmente como um avaliador simples de peso e altura e, como parte do seu **aprimoramento**, foi evoluído para um sistema completo com persistência de dados na nuvem.

## 🚀 O que mudou nesta versão (Aprimoramento)?

- **Antes:** O aplicativo apenas calculava o IMC na tela e perdia os dados ao fechar.
- **Agora:** Integração completa com banco de dados, permitindo salvar, ler e gerenciar um histórico em tempo real (CRUD) que fica guardado na nuvem.

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** [Kotlin](https://kotlinlang.org/) (Desenvolvimento Android Nativo)
- **IDE:** [Android Studio](https://developer.android.com/studio)
- **Banco de Dados:** [Google Cloud Firestore](https://firebase.google.com/docs/firestore) (Firebase NoSQL)

---

## 📦 Estrutura de Dados no Firestore

Os dados agora são estruturados de forma não-relacional no Cloud Firestore sob a coleção `historico_imc`. Cada documento armazena o seguinte modelo:

* `id` (String): Identificador único do documento.
* `nome` (String): Nome completo do usuário.
* `peso` (Number): Peso informado em quilogramas.
* `altura` (Number): Altura informada em metros.
* `resultadoImc` (Number): Valor final do IMC calculado.
* `classificacao` (String): Categoria correspondente ao IMC (ex: "Obesidade").
* `endereco` (String): Endereço residencial do usuário.
* `telefone` (String): Telefone de contato.
* `dataHora` (Number): Timestamp do momento em que o registro foi gerado.

> **Nota de Organização:** No Console do Firebase, as chaves dos campos são exibidas automaticamente em ordem alfabética na interface da web devido ao comportamento padrão do painel do Google, não interferindo na lógica do app.

---

## 🔒 Configuração das Regras de Segurança (Firestore Rules)

Para garantir que o ambiente acadêmico funcione de forma contínua sem a trava padrão de expiração de 30 dias do Firebase, as regras foram liberadas para a etapa de desenvolvimento do protótipo:

```javascript
rules_version = '2';

service cloud.firestore {
  match /databases/{database}/documents {
    match /{document=**} {
      allow read, write: if true;
    }
  }
}