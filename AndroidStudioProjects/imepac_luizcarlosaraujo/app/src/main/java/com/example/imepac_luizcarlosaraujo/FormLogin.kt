package com.example.imepac_luizcarlosaraujo

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class FormLogin : AppCompatActivity() {

  private lateinit var auth: FirebaseAuth

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_form_login)

    auth = FirebaseAuth.getInstance()

    val email = findViewById<EditText>(R.id.editEmail)
    val senha = findViewById<EditText>(R.id.editSenha)
    val botaoLogin = findViewById<Button>(R.id.btnLogin)
    val botaoIrCadastro = findViewById<TextView>(R.id.btnIrCadastro)

    botaoLogin.setOnClickListener {
      val textoEmail = email.text.toString().trim()
      val textoSenha = senha.text.toString().trim()

      when {
        textoEmail.isEmpty() || textoSenha.isEmpty() -> {
          Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
        }

        !Patterns.EMAIL_ADDRESS.matcher(textoEmail).matches() -> {
          Toast.makeText(this, "Email inválido", Toast.LENGTH_SHORT).show()
        }

        else -> {
          auth.signInWithEmailAndPassword(textoEmail, textoSenha)
            .addOnCompleteListener { task ->
              if (task.isSuccessful) {
                Toast.makeText(this, "Login realizado!", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, TelaPrincipal::class.java)
                startActivity(intent)
                finish()
              } else {
                Toast.makeText(
                  this,
                  task.exception?.message ?: "Erro ao fazer login",
                  Toast.LENGTH_LONG
                ).show()
              }
            }
        }
      }
    }

    botaoIrCadastro.setOnClickListener {
      val intent = Intent(this, FormCadastro::class.java)
      startActivity(intent)
    }
  }
}
