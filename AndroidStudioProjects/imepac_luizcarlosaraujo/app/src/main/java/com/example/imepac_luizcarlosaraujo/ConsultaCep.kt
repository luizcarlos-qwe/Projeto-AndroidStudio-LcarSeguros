package com.example.imepac_luizcarlosaraujo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONObject
import java.net.URL

class ConsultaCep : AppCompatActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_consulta_cep)

    val editCep = findViewById<EditText>(R.id.editCep)
    val btnConsultar = findViewById<Button>(R.id.btnConsultarCep)
    val btnVoltar = findViewById<Button>(R.id.btnVoltarCep)

    val textResultado = findViewById<TextView>(R.id.textResultadoCep)
    val textRisco = findViewById<TextView>(R.id.textRiscoCep)

    btnConsultar.setOnClickListener {
      val cep = editCep.text.toString().trim()

      if (cep.isEmpty() || cep.length < 8) {
        Toast.makeText(this, "Digite um CEP válido", Toast.LENGTH_SHORT).show()
      } else {
        consultarCep(cep, textResultado, textRisco)
      }
    }

    btnVoltar.setOnClickListener {
      val intent = Intent(this, TelaPrincipal::class.java)
      startActivity(intent)
      finish()
    }
  }

  private fun consultarCep(
    cep: String,
    textResultado: TextView,
    textRisco: TextView
  ) {
    Thread {
      try {
        val url = URL("https://viacep.com.br/ws/$cep/json/")
        val resposta = url.readText()
        val json = JSONObject(resposta)

        if (json.has("erro")) {
          runOnUiThread {
            Toast.makeText(this, "CEP não encontrado", Toast.LENGTH_SHORT).show()
          }
          return@Thread
        }

        val logradouro = json.optString("logradouro")
        val bairro = json.optString("bairro")
        val cidade = json.optString("localidade")
        val estado = json.optString("uf")

        val risco = calcularRisco(cidade, estado)

        runOnUiThread {
          textResultado.text =
            "Endereço encontrado:\n\n" +
              "Rua: $logradouro\n" +
              "Bairro: $bairro\n" +
              "Cidade: $cidade\n" +
              "Estado: $estado"

          textRisco.text = risco
        }

      } catch (e: Exception) {
        runOnUiThread {
          Toast.makeText(
            this,
            "Erro ao consultar CEP",
            Toast.LENGTH_SHORT
          ).show()
        }
      }
    }.start()
  }

  private fun calcularRisco(cidade: String, estado: String): String {
    return when {
      estado == "RJ" -> {
        "Análise de risco:\n\n" +
          "Taxa de roubo: Alta\n" +
          "Taxa de sinistralidade: Alta\n" +
          "Observação: região com maior risco para seguro veicular."
      }

      estado == "SP" -> {
        "Análise de risco:\n\n" +
          "Taxa de roubo: Alta\n" +
          "Taxa de sinistralidade: Média\n" +
          "Observação: grandes centros costumam ter maior risco."
      }

      cidade.contains("Uberlândia", true) -> {
        "Análise de risco:\n\n" +
          "Taxa de roubo: Média\n" +
          "Taxa de sinistralidade: Média\n" +
          "Observação: cidade de médio/grande porte."
      }

      cidade.contains("Araguari", true) -> {
        "Análise de risco:\n\n" +
          "Taxa de roubo: Baixa\n" +
          "Taxa de sinistralidade: Média\n" +
          "Observação: região com risco moderado para seguro veicular."
      }

      estado == "MG" -> {
        "Análise de risco:\n\n" +
          "Taxa de roubo: Média\n" +
          "Taxa de sinistralidade: Média\n" +
          "Observação: risco padrão para Minas Gerais."
      }

      else -> {
        "Análise de risco:\n\n" +
          "Taxa de roubo: Média\n" +
          "Taxa de sinistralidade: Média\n" +
          "Observação: análise estimada conforme cidade e estado."
      }
    }
  }
}
