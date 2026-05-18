package com.example.imepac_luizcarlosaraujo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ListaSeguros : AppCompatActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_lista_seguros)

    val btnVoltar = findViewById<Button>(R.id.btnVoltarSeguros)

    btnVoltar.setOnClickListener {

      val intent = Intent(this, TelaPrincipal::class.java)
      startActivity(intent)
      finish()
    }
  }
}
