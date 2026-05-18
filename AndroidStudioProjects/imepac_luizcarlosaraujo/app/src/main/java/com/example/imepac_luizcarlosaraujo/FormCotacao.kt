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
          "Preencher todos os campos",
          Toast.LENGTH_SHORT
        ).show()

      } else {

        Toast.makeText(
          this,
          "Solicitação enviada",
          Toast.LENGTH_LONG
        ).show()
      }
    }

    btnVoltar.setOnClickListener {

      val intent = Intent(this, TelaPrincipal::class.java)
      startActivity(intent)
      finish()
    }
  }
}
