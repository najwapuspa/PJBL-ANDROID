package com.example.salwanajwa

import android.icu.text.NumberFormat
import android.icu.text.SimpleDateFormat
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import java.util.Date
import java.util.Locale
import kotlin.collections.listOf

class nota_transaksi : AppCompatActivity() {

    // Data class untuk menu
    data class MenuItem(
        val nama: String,
        val jumlah: Int,
        val hargaSatuan: Int,
    ) {
        val subtotal: Int
            get() = jumlah * hargaSatuan
    }

    // Views
    private lateinit var tvNoNota: TextView
    private lateinit var tvWaktu: TextView
    private lateinit var tvKasir: TextView
    private lateinit var tvSubtotal: TextView
    private lateinit var tvTotal: TextView
    private lateinit var tvTunai: TextView
    private lateinit var tvTotalBayar: TextView
    private lateinit var tvKembalian: TextView


    // Daftar menu
    private val daftarBelanja = listOf(
        MenuItem("Soto", 1, 15000),
        MenuItem("Ketoprak", 1, 15000),
        MenuItem("Coto Makassar", 2, 25000),
        MenuItem("Timlo", 1, 10000),
        MenuItem("Es Teh", 2, 3000),
        MenuItem("Teh Tarik", 1, 10000),
        MenuItem("Teh Panas", 1, 3000),
        MenuItem("Es Jeruk", 3, 4000)

    )

    // Nama kasir
    private val namaKasir = "SALWA"


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_nota_transaksi)

        // Inisialisasi views
        initViews()

        // Set nama kasir
        tvKasir.text = namaKasir

        // Generate nomor nota dan waktu
        generateNoNota()
        generateWaktu()

        // Hitung dan tampilkan data
        hitungDanTampilkan()
    }

    private fun initViews() {
        tvNoNota = findViewById(R.id.tvNoNota)
        tvWaktu = findViewById(R.id.tvWaktu)
        tvKasir = findViewById(R.id.tvKasir)
        tvSubtotal = findViewById(R.id.tvSubtotal)
        tvTotal = findViewById(R.id.tvTotal)
        tvTunai = findViewById(R.id.tvTunai)
        tvTotalBayar = findViewById(R.id.tvTotalBayar)
        tvKembalian = findViewById(R.id.tvKembalian)
    }

    private fun hitungDanTampilkan() {
        // Hitung total belanja
        val totalBelanja = daftarBelanja.sumOf { it.subtotal }


        // Jumlah uang tunai yang dibayarkan
        val uangTunai = 150000

        // Hitung kembalian
        val kembalian = uangTunai - totalBelanja

        // Format ke Rupiah
        val subtotalFormatted = formatRupiah(totalBelanja)
        val tunaiFormatted = formatRupiah(uangTunai)
        val kembalianFormatted = formatRupiah(kembalian)

        // Tampilkan ke TextView
        tvSubtotal.text = subtotalFormatted
        tvTotal.text = subtotalFormatted
        tvTunai.text = tunaiFormatted
        tvTotalBayar.text = tunaiFormatted
        tvKembalian.text = kembalianFormatted
    }

    private fun generateNoNota() {
        // Generate nomor nota otomatis
        val dateFormat = SimpleDateFormat("yyMMdd", Locale.getDefault())
        val dateStr = dateFormat.format(Date())
        val randomNum = (1000..9999).random()
        val noNota = "CS/48/$dateStr/$randomNum"

        tvNoNota.text = noNota
    }

    private fun generateWaktu() {
        // Generate waktu saat ini
        val dateFormat = SimpleDateFormat("dd MMM yy HH:mm", Locale("id", "ID"))
        val waktu = dateFormat.format(Date())

        tvWaktu.text = waktu
    }

    private fun formatRupiah(angka: Int): String {
        // Format angka ke format Rupiah
        val localeID = Locale("id", "ID")
        val formatter = NumberFormat.getNumberInstance(localeID)
        return formatter.format(angka)
    }
}
