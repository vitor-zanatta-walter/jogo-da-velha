package com.example.jogodavelha

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

enum class Jogada {
    X, O, VAZIO
}

class MainActivity : AppCompatActivity() {

    private val tabuleiro: Array<Jogada> = Array(9) { Jogada.VAZIO }
    private var jogadorAtual: Jogada = Jogada.X
    private var contadorJogadas: Int = 0
    private lateinit var botoes: List<ImageView>
    private lateinit var textoAviso: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        textoAviso = findViewById(R.id.aviso)
        findViewById<Button>(R.id.button2).setOnClickListener { iniciarJogo() }

        inicializarBotoes()
        iniciarJogo()
    }

    // Carrega botões na lista e configura listener
    private fun inicializarBotoes() {
        botoes = List(9) { i ->
            val id = resources.getIdentifier("image${i + 1}", "id", packageName)
            val view = findViewById<ImageView>(id)
            view.setOnClickListener { realizarJogada(i) }
            view
        }
    }

    // Reinicia variaveis e tabuleiro
    private fun iniciarJogo() {
        tabuleiro.fill(Jogada.VAZIO)
        jogadorAtual = Jogada.X
        contadorJogadas = 0
        textoAviso.text = "Vez de: X"
        for (imageView in botoes) {
            imageView.setImageResource(0)
            imageView.isEnabled = true
        }
    }

    // Retorna se há um vencedor ou não
    private fun verificarVitoria(): Jogada {
        val combinacoesVitoria = listOf(
            // Horizontais
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
            // Verticais
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
            // Diagonais
            listOf(0, 4, 8), listOf(2, 4, 6)
        )

        for (combinacao in combinacoesVitoria) {
            val (a, b, c) = combinacao
            if (tabuleiro[a] != Jogada.VAZIO && tabuleiro[a] == tabuleiro[b] && tabuleiro[a] == tabuleiro[c]) {
                return tabuleiro[a]
            }
        }

        return Jogada.VAZIO
    }

    // Realiza jogada e atualiza tabuleiro
    private fun realizarJogada(posicao: Int) {
        if (tabuleiro[posicao] == Jogada.VAZIO) {
            tabuleiro[posicao] = jogadorAtual
            val imagemRes = if (jogadorAtual == Jogada.X) R.drawable.xis else R.drawable.bolinha
            botoes[posicao].setImageResource(imagemRes)
            contadorJogadas++

            val vencedor = verificarVitoria()
            if (vencedor != Jogada.VAZIO) {
                textoAviso.text = "Vencedor: $vencedor"
                finalizarJogo()
            } else if (contadorJogadas == 9) {
                textoAviso.text = "Empate!"
            } else {
                jogadorAtual = if (jogadorAtual == Jogada.X) Jogada.O else Jogada.X
                textoAviso.text = "Vez de: $jogadorAtual"
            }
        }
    }

    // Desabilita os botões
    private fun finalizarJogo() {
        for (botao in botoes) {
            botao.isEnabled = false
        }
    }
}