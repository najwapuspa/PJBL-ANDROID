package com.example.salwanajwa

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity


class Formulir_biodata : AppCompatActivity() {
    private lateinit var etNama: EditText
    private lateinit var etNomor: EditText
    private lateinit var etAlamat: EditText
    private lateinit var spAgama: Spinner
    private lateinit var rgKelamin: RadioGroup
    private lateinit var rbLaki: RadioButton
    private lateinit var rbPerempuan: RadioButton
    private lateinit var cbMembaca: CheckBox
    private lateinit var cbMakan: CheckBox
    private lateinit var cbTidur: CheckBox
    private lateinit var cbOlahraga: CheckBox
    private lateinit var btnSimpan: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulir_biodata)

        // Inisialisasi views
        initViews()

        // Setup Spinner Agama
        setupSpinnerAgama()

        // Setup Button Simpan
        btnSimpan.setOnClickListener {
            simpanData()
        }
    }

    private fun initViews() {
        etNama = findViewById(R.id.etNama)
        etNomor = findViewById(R.id.etNomor)
        etAlamat = findViewById(R.id.etAlamat)
        spAgama = findViewById(R.id.spAgama)
        rgKelamin = findViewById(R.id.rgKelamin)
        rbLaki = findViewById(R.id.rbLaki)
        rbPerempuan = findViewById(R.id.rbPerempuan)
        cbMembaca = findViewById(R.id.cbMembaca)
        cbMakan = findViewById(R.id.cbMakan)
        cbTidur = findViewById(R.id.cbTidur)
        cbOlahraga = findViewById(R.id.cbOlahraga)
        btnSimpan = findViewById(R.id.btnSimpan)
    }

    private fun setupSpinnerAgama() {
        val agamaList = arrayOf("Pilih Agama", "Islam", "Kristen", "Katolik", "Hindu", "Buddha", "Konghucu")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, agamaList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spAgama.adapter = adapter
    }

    private fun simpanData() {
        // Ambil data dari form
        val nama = etNama.text.toString().trim()
        val nomor = etNomor.text.toString().trim()
        val alamat = etAlamat.text.toString().trim()
        val agama = spAgama.selectedItem.toString()

        // Validasi input
        if (nama.isEmpty()) {
            etNama.error = "Nama tidak boleh kosong"
            etNama.requestFocus()
            return
        }

        if (nomor.isEmpty()) {
            etNomor.error = "Nomor HP tidak boleh kosong"
            etNomor.requestFocus()
            return
        }

        if (alamat.isEmpty()) {
            etAlamat.error = "Alamat tidak boleh kosong"
            etAlamat.requestFocus()
            return
        }

        if (agama == "Pilih Agama") {
            Toast.makeText(this, "Silakan pilih agama", Toast.LENGTH_SHORT).show()
            return
        }

        // Ambil jenis kelamin
        val selectedKelaminId = rgKelamin.checkedRadioButtonId
        if (selectedKelaminId == -1) {
            Toast.makeText(this, "Silakan pilih jenis kelamin", Toast.LENGTH_SHORT).show()
            return
        }
        val jenisKelamin = findViewById<RadioButton>(selectedKelaminId).text.toString()

        // Ambil hobi yang dipilih
        val hobiList = mutableListOf<String>()
        if (cbMembaca.isChecked) hobiList.add("Membaca")
        if (cbMakan.isChecked) hobiList.add("Makan")
        if (cbTidur.isChecked) hobiList.add("Tidur")
        if (cbOlahraga.isChecked) hobiList.add("Olahraga")

        if (hobiList.isEmpty()) {
            Toast.makeText(this, "Silakan pilih minimal satu hobi", Toast.LENGTH_SHORT).show()
            return
        }

        val hobi = hobiList.joinToString(", ")

        // Tampilkan data yang disimpan
        val message = """
            Data Berhasil Disimpan!
            
            Nama: $nama
            Nomor HP: $nomor
            Alamat: $alamat
            Agama: $agama
            Jenis Kelamin: $jenisKelamin
            Hobi: $hobi
        """.trimIndent()

        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    private fun resetForm() {
        etNama.text.clear()
        etNomor.text.clear()
        etAlamat.text.clear()
        spAgama.setSelection(0)
        rgKelamin.clearCheck()
        cbMembaca.isChecked = false
        cbMakan.isChecked = false
        cbTidur.isChecked = false
        cbOlahraga.isChecked = false
    }
}