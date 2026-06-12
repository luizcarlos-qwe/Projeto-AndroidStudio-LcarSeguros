package com.example.imepac_luizcarlosaraujo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditarCotacaoActivity : AppCompatActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_editar_cotacao)

    val banco = DatabaseHelper(this)

    val idCotacao = intent.getIntExtra("idCotacao", -1)

    val editCpf = findViewById<EditText>(R.id.editCpfEditar)
    val editNome = findViewById<EditText>(R.id.editNomeEditar)
    val editTelefone = findViewById<EditText>(R.id.editTelefoneEditar)
    val editUsoVeiculo = findViewById<EditText>(R.id.editUsoVeiculoEditar)
    val editPlaca = findViewById<EditText>(R.id.editPlacaEditar)
    val editChassi = findViewById<EditText>(R.id.editChassiEditar)
    val editTipoCotacao = findViewById<EditText>(R.id.editTipoCotacaoEditar)

    val btnSalvar = findViewById<Button>(R.id.btnSalvarAlteracoes)
    val btnVoltar = findViewById<Button>(R.id.btnVoltarLista)

    if (idCotacao == -1) {
      Toast.makeText(this, "Cotação não encontrada", Toast.LENGTH_SHORT).show()
      finish()
      return
    }

    val cotacao = banco.buscarCotacaoPorId(idCotacao)

    if (cotacao != null) {
      editCpf.setText(cotacao.cpf)
      editNome.setText(cotacao.nome)
      editTelefone.setText(cotacao.telefone)
      editUsoVeiculo.setText(cotacao.usoVeiculo)
      editPlaca.setText(cotacao.placa)
      editChassi.setText(cotacao.chassi)
      editTipoCotacao.setText(cotacao.tipoCotacao)
    } else {
      Toast.makeText(this, "Cotação não encontrada", Toast.LENGTH_SHORT).show()
      finish()
    }

    btnSalvar.setOnClickListener {
      val cpf = editCpf.text.toString().trim()
      val nome = editNome.text.toString().trim()
      val telefone = editTelefone.text.toString().trim()
      val usoVeiculo = editUsoVeiculo.text.toString().trim()
      val placa = editPlaca.text.toString().trim()
      val chassi = editChassi.text.toString().trim()
      val tipoCotacao = editTipoCotacao.text.toString().trim()

      if (
        cpf.isEmpty() ||
        nome.isEmpty() ||
        telefone.isEmpty() ||
        usoVeiculo.isEmpty() ||
        placa.isEmpty() ||
        chassi.isEmpty() ||
        tipoCotacao.isEmpty()
      ) {
        Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
      } else {
        val atualizou = banco.atualizarCotacao(
          idCotacao,
          cpf,
          nome,
          telefone,
          usoVeiculo,
          placa,
          chassi,
          tipoCotacao
        )

        if (atualizou) {
          Toast.makeText(this, "Cotação atualizada com sucesso!", Toast.LENGTH_SHORT).show()

          val intent = Intent(this, ListaCotacoesActivity::class.java)
          startActivity(intent)
          finish()
        } else {
          Toast.makeText(this, "Erro ao atualizar cotação", Toast.LENGTH_SHORT).show()
        }
      }
    }

    btnVoltar.setOnClickListener {
      val intent = Intent(this, ListaCotacoesActivity::class.java)
      startActivity(intent)
      finish()
    }
  }
}
