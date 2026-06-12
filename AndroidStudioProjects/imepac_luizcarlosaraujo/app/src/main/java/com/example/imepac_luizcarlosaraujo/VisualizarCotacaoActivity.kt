package com.example.imepac_luizcarlosaraujo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class VisualizarCotacaoActivity : AppCompatActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_visualizar_cotacao)

    val banco = DatabaseHelper(this)

    val idCotacao = intent.getIntExtra("idCotacao", -1)

    val textDadosCotacao = findViewById<TextView>(R.id.textDadosCotacao)
    val btnEditar = findViewById<Button>(R.id.btnEditarVisualizacao)
    val btnVoltar = findViewById<Button>(R.id.btnVoltarListaVisualizacao)

    if (idCotacao == -1) {
      Toast.makeText(this, "Cotação não encontrada", Toast.LENGTH_SHORT).show()
      finish()
      return
    }

    val cotacao = banco.buscarCotacaoPorId(idCotacao)

    if (cotacao != null) {
      textDadosCotacao.text = """
        Código: ${cotacao.id}

        CPF: ${cotacao.cpf}
        Nome: ${cotacao.nome}
        Telefone: ${cotacao.telefone}
        Uso do veículo: ${cotacao.usoVeiculo}
        Placa: ${cotacao.placa}
        Chassi: ${cotacao.chassi}
        Tipo de cotação: ${cotacao.tipoCotacao}
      """.trimIndent()
    } else {
      Toast.makeText(this, "Cotação não encontrada", Toast.LENGTH_SHORT).show()
      finish()
    }

    btnEditar.setOnClickListener {
      val intent = Intent(this, EditarCotacaoActivity::class.java)
      intent.putExtra("idCotacao", idCotacao)
      startActivity(intent)
    }

    btnVoltar.setOnClickListener {
      val intent = Intent(this, ListaCotacoesActivity::class.java)
      startActivity(intent)
      finish()
    }
  }
}
