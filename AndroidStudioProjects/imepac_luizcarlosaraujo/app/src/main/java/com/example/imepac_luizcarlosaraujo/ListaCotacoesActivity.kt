package com.example.imepac_luizcarlosaraujo

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ListaCotacoesActivity : AppCompatActivity() {

  private var paginaAtual = 0
  private val limitePorPagina = 5

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_lista_cotacoes)

    val banco = DatabaseHelper(this)

    val editBuscarCpf = findViewById<EditText>(R.id.editBuscarCpf)
    val btnBuscarCpf = findViewById<Button>(R.id.btnBuscarCpf)
    val listaContainer = findViewById<LinearLayout>(R.id.listaContainer)

    val btnPaginaAnterior = findViewById<Button>(R.id.btnPaginaAnterior)
    val btnProximaPagina = findViewById<Button>(R.id.btnProximaPagina)
    val btnVoltarMenu = findViewById<Button>(R.id.btnVoltarMenuLista)

    fun criarBotaoIcone(
      texto: String,
      corIcone: String,
      corBorda: String
    ): Button {

      val botao = Button(this)

      botao.text = texto
      botao.textSize = 22f
      botao.gravity = Gravity.CENTER
      botao.setTextColor(Color.parseColor(corIcone))
      botao.setPadding(0, 0, 0, 4)

      val fundoBotao = GradientDrawable()
      fundoBotao.setColor(Color.WHITE)
      fundoBotao.cornerRadius = 18f
      fundoBotao.setStroke(2, Color.parseColor(corBorda))

      botao.background = fundoBotao

      val params = LinearLayout.LayoutParams(95, 95)
      params.setMargins(0, 0, 0, 10)

      botao.layoutParams = params

      return botao
    }

    fun carregarCotacoes() {

      listaContainer.removeAllViews()

      val cpfBusca = editBuscarCpf.text.toString().trim()

      val offset = paginaAtual * limitePorPagina

      val cotacoes = banco.buscarCotacoesResumoPorCpf(
        cpfBusca,
        limitePorPagina,
        offset
      )

      if (cotacoes.isEmpty()) {

        val textoVazio = TextView(this)

        textoVazio.text = "Nenhuma cotação encontrada."
        textoVazio.textSize = 16f
        textoVazio.setTextColor(Color.parseColor("#111111"))
        textoVazio.setPadding(16, 24, 16, 24)

        listaContainer.addView(textoVazio)

      } else {

        for (cotacao in cotacoes) {

          val card = LinearLayout(this)

          card.orientation = LinearLayout.HORIZONTAL
          card.gravity = Gravity.CENTER_VERTICAL
          card.setPadding(20, 18, 18, 18)

          val fundoCard = GradientDrawable()
          fundoCard.setColor(Color.WHITE)
          fundoCard.cornerRadius = 24f
          fundoCard.setStroke(2, Color.parseColor("#E5E5E5"))

          card.background = fundoCard

          val paramsCard = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
          )

          paramsCard.setMargins(0, 0, 0, 18)

          card.layoutParams = paramsCard

          val blocoTexto = LinearLayout(this)

          blocoTexto.orientation = LinearLayout.VERTICAL

          val paramsTexto = LinearLayout.LayoutParams(
            0,
            LinearLayout.LayoutParams.WRAP_CONTENT,
            1f
          )

          blocoTexto.layoutParams = paramsTexto

          val textNome = TextView(this)

          textNome.text = cotacao.nome
          textNome.textSize = 16f
          textNome.setTypeface(null, Typeface.BOLD)
          textNome.setTextColor(Color.parseColor("#E51B23"))

          val textPlaca = TextView(this)

          textPlaca.text = "Placa: ${cotacao.placa}"
          textPlaca.textSize = 14f
          textPlaca.setTextColor(Color.parseColor("#111111"))

          val textCodigo = TextView(this)

          textCodigo.text = "Código: ${cotacao.id}"
          textCodigo.textSize = 12f
          textCodigo.setTextColor(Color.parseColor("#777777"))

          blocoTexto.addView(textNome)
          blocoTexto.addView(textPlaca)
          blocoTexto.addView(textCodigo)

          val areaBotoes = LinearLayout(this)

          areaBotoes.orientation = LinearLayout.VERTICAL
          areaBotoes.gravity = Gravity.CENTER

          val btnVisualizar = criarBotaoIcone(
            "👁",
            "#111111",
            "#DDDDDD"
          )

          btnVisualizar.contentDescription = "Visualizar cotação"

          val btnEditar = criarBotaoIcone(
            "✎",
            "#E51B23",
            "#E51B23"
          )

          btnEditar.contentDescription = "Editar cotação"

          val btnExcluir = criarBotaoIcone(
            "🗑",
            "#D6A900",
            "#FFD400"
          )

          btnExcluir.contentDescription = "Excluir cotação"

          btnVisualizar.setOnClickListener {

            val intent = Intent(
              this,
              VisualizarCotacaoActivity::class.java
            )

            intent.putExtra("idCotacao", cotacao.id)

            startActivity(intent)
          }

          btnEditar.setOnClickListener {

            val intent = Intent(
              this,
              EditarCotacaoActivity::class.java
            )

            intent.putExtra("idCotacao", cotacao.id)

            startActivity(intent)
          }

          btnExcluir.setOnClickListener {

            val alerta = androidx.appcompat.app.AlertDialog.Builder(this)

            alerta.setTitle("Excluir cotação")

            alerta.setMessage(
              "Você tem certeza que deseja excluir esta cotação?"
            )

            alerta.setPositiveButton("Sim") { _, _ ->

              val excluiu = banco.excluirCotacao(cotacao.id)

              if (excluiu) {

                Toast.makeText(
                  this,
                  "Cotação excluída com sucesso!",
                  Toast.LENGTH_SHORT
                ).show()

                carregarCotacoes()

              } else {

                Toast.makeText(
                  this,
                  "Erro ao excluir cotação",
                  Toast.LENGTH_SHORT
                ).show()
              }
            }

            alerta.setNegativeButton("Cancelar", null)

            alerta.show()
          }

          areaBotoes.addView(btnVisualizar)
          areaBotoes.addView(btnEditar)
          areaBotoes.addView(btnExcluir)

          card.addView(blocoTexto)
          card.addView(areaBotoes)

          listaContainer.addView(card)
        }
      }
    }

    carregarCotacoes()

    btnBuscarCpf.setOnClickListener {

      paginaAtual = 0
      carregarCotacoes()
    }

    btnProximaPagina.setOnClickListener {

      paginaAtual++
      carregarCotacoes()
    }

    btnPaginaAnterior.setOnClickListener {

      if (paginaAtual > 0) {

        paginaAtual--
        carregarCotacoes()

      } else {

        Toast.makeText(
          this,
          "Você já está na primeira página",
          Toast.LENGTH_SHORT
        ).show()
      }
    }

    btnVoltarMenu.setOnClickListener {

      val intent = Intent(this, TelaPrincipal::class.java)

      startActivity(intent)

      finish()
    }
  }
}
