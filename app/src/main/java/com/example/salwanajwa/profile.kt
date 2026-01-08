package com.example.salwanajwa

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class profile : AppCompatActivity() {

    private lateinit var  imgProfile: ImageView
    private lateinit var tvNama: TextView
    private lateinit var tvUsername: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvNomorHp: TextView
    private lateinit var tvAlamat: TextView
    private lateinit var btnEdit: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.imgProfile)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inisialisasi views
        initViews()

        // set click Listener
        btnEdit.setOnClickListener {
            saveProfile()
        }

        // Set click Listener profile
        imgProfile.setOnClickListener {
            // TODO: Implementasi untuk mengubah foto profil
            Toast.makeText(this, "Ubah foto profil", Toast.LENGTH_SHORT).show()
    }
}

    private fun initViews(){
        imgProfile = findViewById(R.id.imgProfile)
        tvNama = findViewById(R.id.tvNama)
        tvUsername = findViewById(R.id.tvUsername)
        tvEmail = findViewById(R.id.tvEmail)
        tvNomorHp = findViewById(R.id.tvNomorHp)
        tvAlamat = findViewById(R.id.tvAlamat)
        btnEdit = findViewById(R.id.btnEdit)

    }
    private fun  saveProfile() {
        // Ambil dari Textviews
        val nama = tvNama.text.toString()
        val username = tvUsername.text.toString()
        val email = tvEmail.text.toString()
        val nomorHp = tvNomorHp.text.toString()
        val Alamat = tvAlamat.text.toString()

        // Validasi data
        if (nama.isEmpty() || username.isEmpty() || email.isEmpty())
            Toast.makeText(this, "Mohon lengkapi data profil", Toast.LENGTH_SHORT).show()
        return
        Toast.makeText(this, "Profil berhasil disimpan", Toast.LENGTH_SHORT).show()

        // Opsional: Kembali ke activity sebelumnya
        // finish()
    }

    // Fungsi helper untuk validasi email (opsional)
    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    // Fungsi helper untuk validasi nomor HP (opsional)
    private fun isValidPhoneNumber(phone: String): Boolean {
        return phone.matches(Regex("^\\+?[0-9]{10,15}$"))
    }
}
