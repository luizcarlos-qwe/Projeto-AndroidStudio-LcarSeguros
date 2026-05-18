package com.example.imepac_luizcarlosaraujo

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    val intent = Intent(this, FormLogin::class.java)
    startActivity(intent)
    finish()
  }
}
