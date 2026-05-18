package com.example.imepac_luizcarlosaraujo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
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
    val btnSair = findViewById<Button>(R.id.btnSair)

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

    btnSair.setOnClickListener {
      FirebaseAuth.getInstance().signOut()

      val intent = Intent(this, FormLogin::class.java)
      startActivity(intent)
      finish()
    }
  }
}
