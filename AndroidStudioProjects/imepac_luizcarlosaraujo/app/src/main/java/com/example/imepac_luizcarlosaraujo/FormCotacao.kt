package com.example.imepac_luizcarlosaraujo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FormCotacao : AppCompatActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_form_cotacao)

    val banco = DatabaseHelper(this)

    val cpf = findViewById<EditText>(R.id.editCpf)
    val nome = findViewById<EditText>(R.id.editNome)
    val telefone = findViewById<EditText>(R.id.editTelefone)
    val usoVeiculo = findViewById<EditText>(R.id.editUsoVeiculo)
    val placa = findViewById<EditText>(R.id.editPlaca)
    val chassi = findViewById<EditText>(R.id.editChassi)
    val tipoCotacao = findViewById<EditText>(R.id.editTipoCotacao)

    val btnEnviar = findViewById<Button>(R.id.btnEnviarCotacao)
    val btnVoltar = findViewById<TextView>(R.id.btnVoltarMenu)

    btnEnviar.setOnClickListener {

      val textoCpf = cpf.text.toString().trim()
      val textoNome = nome.text.toString().trim()
      val textoTelefone = telefone.text.toString().trim()
      val textoUsoVeiculo = usoVeiculo.text.toString().trim()
      val textoPlaca = placa.text.toString().trim()
      val textoChassi = chassi.text.toString().trim()
      val textoTipoCotacao = tipoCotacao.text.toString().trim()

      if (
        textoCpf.isEmpty() ||
        textoNome.isEmpty() ||
        textoTelefone.isEmpty() ||
        textoUsoVeiculo.isEmpty() ||
        textoPlaca.isEmpty() ||
        textoChassi.isEmpty() ||
        textoTipoCotacao.isEmpty()
      ) {
        Toast.makeText(
          this,
          "Preencha todos os campos",
          Toast.LENGTH_SHORT
        ).show()
      } else {

        val salvou = banco.inserirCotacao(
          textoCpf,
          textoNome,
          textoTelefone,
          textoUsoVeiculo,
          textoPlaca,
          textoChassi,
          textoTipoCotacao
        )

        if (salvou) {
          Toast.makeText(
            this,
            "Cotação salva com sucesso!",
            Toast.LENGTH_LONG
          ).show()

          cpf.text.clear()
          nome.text.clear()
          telefone.text.clear()
          usoVeiculo.text.clear()
          placa.text.clear()
          chassi.text.clear()
          tipoCotacao.text.clear()

        } else {
          Toast.makeText(
            this,
            "Erro ao salvar cotação",
            Toast.LENGTH_SHORT
          ).show()
        }
      }
    }

    btnVoltar.setOnClickListener {
      val intent = Intent(this, TelaPrincipal::class.java)
      startActivity(intent)
      finish()
    }
  }
}
