package com.example.salwanajwa

import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.Window
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class exit : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Pastikan nama layout Activity Anda sesuai di sini
        setContentView((R.layout.activity_exit))

        val btnExitApp = findViewById<Button>(R.id.btnYes)


        // 2. Pasang Listener (OnClickListener)
        btnExitApp.setOnClickListener {
            showCustomExitDialog() // Panggil fungsi untuk menampilkan dialog kustom
        }
    }

    private fun showCustomExitDialog() {
        // Inisialisasi Dialog
        val dialog = Dialog(this)

        // Menghilangkan title bar default
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)

        // Mengatur layout dialog menggunakan file XML kustom
        dialog.setContentView((R.layout. activity_exit))

        // Mengatur agar background window dialog menjadi transparan
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val btnYes = dialog.findViewById<Button>(R.id.btnYes)
        val btnNo = dialog.findViewById<Button>(R.id.btnNo)


        // ---  untuk Tombol YA ---
        btnYes.setOnClickListener {
            dialog.dismiss() // Tutup dialog
            finish()         // Keluar dari Activity (dan aplikasi)
        }

        // ---  untuk Tombol TIDAK ---
        btnNo.setOnClickListener {
            dialog.dismiss() // Tutup dialog, aplikasi tetap berjalan di menu
        }

        // Tampilkan dialog
        dialog.show()
    }
}