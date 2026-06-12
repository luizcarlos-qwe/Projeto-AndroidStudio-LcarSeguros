package com.example.imepac_luizcarlosaraujo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONObject
import java.net.HttpURLConnection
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
      val cepDigitado = editCep.text.toString().trim()
      val cepLimpo = cepDigitado.replace("[^0-9]".toRegex(), "")

      if (cepLimpo.length != 8) {
        Toast.makeText(this, "Digite um CEP válido com 8 números", Toast.LENGTH_SHORT).show()
      } else {
        consultarCep(cepLimpo, textResultado, textRisco)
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
        val conexao = url.openConnection() as HttpURLConnection

        conexao.requestMethod = "GET"
        conexao.connectTimeout = 10000
        conexao.readTimeout = 10000
        conexao.doInput = true

        val resposta = conexao.inputStream.bufferedReader().use { it.readText() }

        val json = JSONObject(resposta)

        if (json.has("erro")) {
          runOnUiThread {
            textResultado.text = "CEP não encontrado."
            textRisco.text = "Não foi possível gerar análise de risco."
            Toast.makeText(this, "CEP não encontrado", Toast.LENGTH_SHORT).show()
          }
          return@Thread
        }

        val logradouro = json.optString("logradouro", "Não informado")
        val bairro = json.optString("bairro", "Não informado")
        val cidade = json.optString("localidade", "Não informado")
        val estado = json.optString("uf", "Não informado")
        val ddd = json.optString("ddd", "Não informado")

        val risco = calcularRisco(cidade, estado)

        runOnUiThread {
          textResultado.text =
            "Endereço encontrado:\n\n" +
              "CEP: $cep\n" +
              "Rua: $logradouro\n" +
              "Bairro: $bairro\n" +
              "Cidade: $cidade\n" +
              "Estado: $estado\n" +
              "DDD: $ddd"

          textRisco.text = risco
        }

        conexao.disconnect()

      } catch (e: Exception) {
        runOnUiThread {
          textResultado.text = "Erro ao consultar CEP."
          textRisco.text = "Verifique sua conexão ou tente novamente."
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
      estado.equals("RJ", true) -> {
        "Análise de risco:\n\n" +
          "Taxa de roubo: Alta\n" +
          "Taxa de sinistralidade: Alta\n" +
          "Observação: região com maior risco para seguro veicular."
      }

      estado.equals("SP", true) -> {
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

      estado.equals("MG", true) -> {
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
