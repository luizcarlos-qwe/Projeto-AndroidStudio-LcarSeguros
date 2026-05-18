package com.example.imepac_luizcarlosaraujo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ContatoCorretora : AppCompatActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_contato_corretora)

    val btnVoltar = findViewById<Button>(R.id.btnVoltarContato)

    btnVoltar.setOnClickListener {
      val intent = Intent(this, TelaPrincipal::class.java)
      startActivity(intent)
      finish()
    }
  }
}
