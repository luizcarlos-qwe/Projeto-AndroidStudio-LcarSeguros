package com.example.imepac_luizcarlosaraujo

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

data class CotacaoResumo(
  val id: Int,
  val nome: String,
  val placa: String,
  val cpf: String
)

data class CotacaoCompleta(
  val id: Int,
  val cpf: String,
  val nome: String,
  val telefone: String,
  val usoVeiculo: String,
  val placa: String,
  val chassi: String,
  val tipoCotacao: String
)

class DatabaseHelper(context: Context) :
  SQLiteOpenHelper(context, "lps.db", null, 1) {

  override fun onCreate(db: SQLiteDatabase) {
    db.execSQL(
      """
      CREATE TABLE cotacoes (
          id INTEGER PRIMARY KEY AUTOINCREMENT,
          cpf TEXT,
          nome TEXT,
          telefone TEXT,
          usoVeiculo TEXT,
          placa TEXT,
          chassi TEXT,
          tipoCotacao TEXT
      )
      """.trimIndent()
    )
  }

  override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
    db.execSQL("DROP TABLE IF EXISTS cotacoes")
    onCreate(db)
  }

  fun inserirCotacao(
    cpf: String,
    nome: String,
    telefone: String,
    usoVeiculo: String,
    placa: String,
    chassi: String,
    tipoCotacao: String
  ): Boolean {
    val db = writableDatabase

    val valores = ContentValues()
    valores.put("cpf", cpf)
    valores.put("nome", nome)
    valores.put("telefone", telefone)
    valores.put("usoVeiculo", usoVeiculo)
    valores.put("placa", placa)
    valores.put("chassi", chassi)
    valores.put("tipoCotacao", tipoCotacao)

    val resultado = db.insert("cotacoes", null, valores)
    return resultado != -1L
  }

  fun listarCotacoes(limite: Int, offset: Int): String {
    val db = readableDatabase

    val cursor = db.rawQuery(
      "SELECT * FROM cotacoes ORDER BY id DESC LIMIT ? OFFSET ?",
      arrayOf(limite.toString(), offset.toString())
    )

    var resultado = ""

    if (cursor.count == 0) {
      resultado = "Nenhuma cotação cadastrada."
    } else {
      while (cursor.moveToNext()) {
        val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
        val cpf = cursor.getString(cursor.getColumnIndexOrThrow("cpf"))
        val nome = cursor.getString(cursor.getColumnIndexOrThrow("nome"))
        val telefone = cursor.getString(cursor.getColumnIndexOrThrow("telefone"))
        val usoVeiculo = cursor.getString(cursor.getColumnIndexOrThrow("usoVeiculo"))
        val placa = cursor.getString(cursor.getColumnIndexOrThrow("placa"))
        val chassi = cursor.getString(cursor.getColumnIndexOrThrow("chassi"))
        val tipoCotacao = cursor.getString(cursor.getColumnIndexOrThrow("tipoCotacao"))

        resultado += """
          Código: $id
          Nome: $nome
          CPF: $cpf
          Telefone: $telefone
          Uso: $usoVeiculo
          Placa: $placa
          Chassi: $chassi
          Tipo: $tipoCotacao

          -------------------------

        """.trimIndent()
      }
    }

    cursor.close()
    return resultado
  }

  fun buscarCotacoesResumoPorCpf(
    cpfBusca: String,
    limite: Int,
    offset: Int
  ): ArrayList<CotacaoResumo> {

    val lista = ArrayList<CotacaoResumo>()
    val db = readableDatabase

    val cursor = db.rawQuery(
      """
      SELECT id, nome, placa, cpf FROM cotacoes
      WHERE cpf LIKE ?
      ORDER BY id DESC
      LIMIT ? OFFSET ?
      """.trimIndent(),
      arrayOf("%$cpfBusca%", limite.toString(), offset.toString())
    )

    while (cursor.moveToNext()) {
      val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
      val nome = cursor.getString(cursor.getColumnIndexOrThrow("nome"))
      val placa = cursor.getString(cursor.getColumnIndexOrThrow("placa"))
      val cpf = cursor.getString(cursor.getColumnIndexOrThrow("cpf"))

      lista.add(CotacaoResumo(id, nome, placa, cpf))
    }

    cursor.close()
    return lista
  }

  fun buscarCotacaoPorId(idBusca: Int): CotacaoCompleta? {
    val db = readableDatabase

    val cursor = db.rawQuery(
      "SELECT * FROM cotacoes WHERE id = ?",
      arrayOf(idBusca.toString())
    )

    var cotacao: CotacaoCompleta? = null

    if (cursor.moveToFirst()) {
      cotacao = CotacaoCompleta(
        id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
        cpf = cursor.getString(cursor.getColumnIndexOrThrow("cpf")),
        nome = cursor.getString(cursor.getColumnIndexOrThrow("nome")),
        telefone = cursor.getString(cursor.getColumnIndexOrThrow("telefone")),
        usoVeiculo = cursor.getString(cursor.getColumnIndexOrThrow("usoVeiculo")),
        placa = cursor.getString(cursor.getColumnIndexOrThrow("placa")),
        chassi = cursor.getString(cursor.getColumnIndexOrThrow("chassi")),
        tipoCotacao = cursor.getString(cursor.getColumnIndexOrThrow("tipoCotacao"))
      )
    }

    cursor.close()
    return cotacao
  }

  fun atualizarCotacao(
    id: Int,
    cpf: String,
    nome: String,
    telefone: String,
    usoVeiculo: String,
    placa: String,
    chassi: String,
    tipoCotacao: String
  ): Boolean {
    val db = writableDatabase

    val valores = ContentValues()
    valores.put("cpf", cpf)
    valores.put("nome", nome)
    valores.put("telefone", telefone)
    valores.put("usoVeiculo", usoVeiculo)
    valores.put("placa", placa)
    valores.put("chassi", chassi)
    valores.put("tipoCotacao", tipoCotacao)

    val resultado = db.update(
      "cotacoes",
      valores,
      "id = ?",
      arrayOf(id.toString())
    )

    return resultado > 0
  }

  fun excluirCotacao(id: Int): Boolean {
    val db = writableDatabase
    val resultado = db.delete("cotacoes", "id = ?", arrayOf(id.toString()))
    return resultado > 0
  }
}
