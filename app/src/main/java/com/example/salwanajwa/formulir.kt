package com.example.salwanajwa

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class formulir : AppCompatActivity() {

    private lateinit var cardFormulir: CardView
    private lateinit var cardKalkulator: CardView
    private lateinit var cardNota: CardView
    private lateinit var cardSuhu: CardView
    private lateinit var cardProfile: CardView
    private lateinit var cardExit: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulir)

        // mengambil ID CardView
        cardFormulir = findViewById(R.id.cardFormulir)
        cardKalkulator = findViewById(R.id.cardKalkulator)
        cardNota = findViewById(R.id.cardNota)
        cardSuhu = findViewById(R.id.cardSuhu)
        cardProfile = findViewById(R.id.cardProfile)
        cardExit = findViewById(R.id.cardExit)

        // menuju activity masing-masing
        cardFormulir.setOnClickListener {
            startActivity(Intent(this, Formulir_biodata::class.java))
        }

        cardKalkulator.setOnClickListener {
            startActivity(Intent(this, kalkulator::class.java))
        }

        cardNota.setOnClickListener {
            startActivity(Intent(this, nota_transaksi ::class.java))
        }

        cardSuhu.setOnClickListener {
            startActivity(Intent(this, Konversi_suhu::class.java))
        }

        cardProfile.setOnClickListener {
            startActivity(Intent(this, profile::class.java))
        }

        // Exit — menuju layout exit
        cardExit.setOnClickListener {
            finish()
        }
    }
}
