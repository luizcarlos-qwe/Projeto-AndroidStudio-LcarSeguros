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
import com.google.firebase.auth.UserProfileChangeRequest

class FormCadastro : AppCompatActivity() {

  private lateinit var auth: FirebaseAuth

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_form_cadastro)

    auth = FirebaseAuth.getInstance()

    val email = findViewById<EditText>(R.id.editEmailCadastro)
    val usuario = findViewById<EditText>(R.id.editUsuarioCadastro)
    val senha = findViewById<EditText>(R.id.editSenhaCadastro)

    val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)
    val btnVoltarLogin = findViewById<TextView>(R.id.btnVoltarLogin)

    btnCadastrar.setOnClickListener {
      val textoEmail = email.text.toString().trim()
      val textoUsuario = usuario.text.toString().trim()
      val textoSenha = senha.text.toString().trim()

      when {
        textoEmail.isEmpty() || textoUsuario.isEmpty() || textoSenha.isEmpty() -> {
          Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
        }

        !Patterns.EMAIL_ADDRESS.matcher(textoEmail).matches() -> {
          Toast.makeText(this, "Email inválido", Toast.LENGTH_SHORT).show()
        }

        textoUsuario.length < 3 -> {
          Toast.makeText(this, "Usuário deve ter no mínimo 3 caracteres", Toast.LENGTH_SHORT).show()
        }

        textoSenha.length < 6 -> {
          Toast.makeText(this, "Senha deve ter no mínimo 6 caracteres", Toast.LENGTH_SHORT).show()
        }

        else -> {
          auth.createUserWithEmailAndPassword(textoEmail, textoSenha)
            .addOnCompleteListener { task ->
              if (task.isSuccessful) {

                val usuarioFirebase = auth.currentUser

                val perfil = UserProfileChangeRequest.Builder()
                  .setDisplayName(textoUsuario)
                  .build()

                usuarioFirebase?.updateProfile(perfil)
                  ?.addOnCompleteListener {
                    Toast.makeText(this, "Cadastro concluído", Toast.LENGTH_LONG).show()

                    val intent = Intent(this, FormLogin::class.java)
                    startActivity(intent)
                    finish()
                  }

              } else {
                Toast.makeText(
                  this,
                  task.exception?.message ?: "Erro ao cadastrar",
                  Toast.LENGTH_LONG
                ).show()
              }
            }
        }
      }
    }

    btnVoltarLogin.setOnClickListener {
      val intent = Intent(this, FormLogin::class.java)
      startActivity(intent)
      finish()
    }
  }
}
