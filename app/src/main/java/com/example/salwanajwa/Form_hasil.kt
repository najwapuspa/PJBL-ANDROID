package com.example.salwanajwa

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Form_hasil : AppCompatActivity() {
    private lateinit var tvNamaHasil: TextView
    private lateinit var tvNomorHasil: TextView
    private lateinit var tvAlamatHasil: TextView
    private lateinit var tvAgamaHasil: TextView
    private lateinit var tvKelaminHasil: TextView
    private lateinit var tvHobiHasil: TextView
    private lateinit var btnKembali: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_hasil)

        // Inisialisasi views
        initViews()

        // Ambil data
        ambilDataIntent()

        // Setup button kembali
        btnKembali.setOnClickListener {
            finish()
        }
    }

    private fun initViews() {
        tvNamaHasil = findViewById<EditText>(R.id.tvNamaHasil)
        tvNomorHasil = findViewById<EditText>(R.id.tvNomorHasil)
        tvAlamatHasil = findViewById<EditText>(R.id.tvAlamatHasil)
        tvAgamaHasil = findViewById<EditText>(R.id.tvAgamaHasil)
        tvKelaminHasil = findViewById<EditText>(R.id.tvKelaminHasil)
        tvHobiHasil = findViewById<EditText>(R.id.tvHobiHasil) }

    private fun ambilDataIntent() {
        // Ambil data yang dikirim dari MainActivity
        val nama = intent.getStringExtra("NAMA") ?: "-"
        val nomor = intent.getStringExtra("NOMOR") ?: "-"
        val alamat = intent.getStringExtra("ALAMAT") ?: "-"
        val agama = intent.getStringExtra("AGAMA") ?: "-"
        val kelamin = intent.getStringExtra("KELAMIN") ?: "-"
        val hobi = intent.getStringExtra("HOBI") ?: "-"

        // Tampilkan data ke TextView
        tvNamaHasil.text = nama
        tvNomorHasil.text = nomor
        tvAlamatHasil.text = alamat
        tvAgamaHasil.text = agama
        tvKelaminHasil.text = kelamin
        tvHobiHasil.text = hobi
    }
}