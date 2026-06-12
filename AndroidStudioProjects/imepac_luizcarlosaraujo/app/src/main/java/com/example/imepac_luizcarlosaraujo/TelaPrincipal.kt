package com.example.imepac_luizcarlosaraujo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class TelaPrincipal : AppCompatActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContentView(R.layout.activity_tela_principal)

    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
      val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
      v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
      insets
    }

    val btnCotacao = findViewById<Button>(R.id.btnCotacao)
    val btnListaSeguros = findViewById<Button>(R.id.btnListaSeguros)
    val btnContato = findViewById<Button>(R.id.btnContato)
    val btnConsultaCep = findViewById<Button>(R.id.btnConsultaCep)

    // NOVO BOTÃO
    val btnListaCotacoes = findViewById<Button>(R.id.btnListaCotacoes)

    val btnSair = findViewById<Button>(R.id.btnSair)

    val textNomeUsuario = findViewById<TextView>(R.id.textNomeUsuario)
    val textEmailUsuario = findViewById<TextView>(R.id.textEmailUsuario)

    val usuarioAtual = FirebaseAuth.getInstance().currentUser

    val nomeUsuario = usuarioAtual?.displayName ?: "Usuário"
    val emailUsuario = usuarioAtual?.email ?: "Email não encontrado"

    textNomeUsuario.text = "Olá, $nomeUsuario"
    textEmailUsuario.text = emailUsuario

    btnCotacao.setOnClickListener {
      val intent = Intent(this, FormCotacao::class.java)
      startActivity(intent)
    }

    btnListaSeguros.setOnClickListener {
      val intent = Intent(this, ListaSeguros::class.java)
      startActivity(intent)
    }

    btnContato.setOnClickListener {
      val intent = Intent(this, ContatoCorretora::class.java)
      startActivity(intent)
    }

    btnConsultaCep.setOnClickListener {
      val intent = Intent(this, ConsultaCep::class.java)
      startActivity(intent)
    }

    // ABRIR LISTA DE COTAÇÕES
    btnListaCotacoes.setOnClickListener {
      val intent = Intent(this, ListaCotacoesActivity::class.java)
      startActivity(intent)
    }

    btnSair.setOnClickListener {
      FirebaseAuth.getInstance().signOut()

      val intent = Intent(this, FormLogin::class.java)
      startActivity(intent)
      finish()
    }
  }
}
