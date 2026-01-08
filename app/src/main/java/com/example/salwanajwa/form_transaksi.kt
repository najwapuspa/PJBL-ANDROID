package com.example.salwanajwa

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class form_transaksi : AppCompatActivity() {

    // Data class untuk menu
    data class MenuItem(
        val name: String,
        val price: Int,
        var quantity: Int = 0
    )

    // List menu makanan
    private val foodItems = mutableListOf(
        MenuItem("Soto", 5000),
        MenuItem("Timlo", 10000),
        MenuItem("Kare", 12000),
        MenuItem("Ketoprak", 15000),
        MenuItem("Coto Makassar", 25000)
    )

    // List menu minuman
    private val drinkItems = mutableListOf(
        MenuItem("Es Teh", 3000),
        MenuItem("Es Jeruk", 4000),
        MenuItem("Teh Panas", 3000),
        MenuItem("Teh Tarik", 10000),
        MenuItem("Air Mineral", 5000)
    )

    // TextViews untuk counter
    private val counterTextViews = mutableListOf<EditText>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_form_transaksi)

        // Setup buttons untuk makanan (1-5)
        setupMenuButtons(1, 5, foodItems)

        // Setup buttons untuk minuman (7-11)
        setupMenuButtons(7, 11, drinkItems)
    }

    private fun setupMenuButtons(startIndex: Int, endIndex: Int, items: MutableList<MenuItem>) {
        var itemIndex = 0

        for (i in startIndex..endIndex) {
            val btnMinus = findViewById<Button>(resources.getIdentifier("btnMinus$i", "id", packageName))
            val btnPlus = findViewById<Button>(resources.getIdentifier("btnPlus$i", "id", packageName))
            val tvCount = findViewById<TextView>(resources.getIdentifier("tvCount$i", "id", packageName))

            val currentItemIndex = itemIndex

            // Button Plus
            btnPlus.setOnClickListener {
                items[currentItemIndex].quantity++
                updateCounter(tvCount, items[currentItemIndex].quantity)
            }

            // Button Minus
            btnMinus.setOnClickListener {
                if (items[currentItemIndex].quantity > 0) {
                    items[currentItemIndex].quantity--
                    updateCounter(tvCount, items[currentItemIndex].quantity)
                } else {
                    Toast.makeText(this, "Jumlah tidak bisa kurang dari 0", Toast.LENGTH_SHORT).show()
                }
            }

            itemIndex++
        }
    }

    private fun updateCounter(textView: TextView, count: Int) {
        textView.text = count.toString()
    }

    // Fungsi untuk menghitung total pesanan
    private fun calculateTotal(): Int {
        var total = 0

        // Hitung total makanan
        for (item in foodItems) {
            total += item.price * item.quantity
        }

        // Hitung total minuman
        for (item in drinkItems) {
            total += item.price * item.quantity
        }

        return total
    }

    // Fungsi untuk mendapatkan detail pesanan
    private fun getOrderDetails(): String {
        val orderDetails = StringBuilder()
        orderDetails.append("=== DETAIL PESANAN ===\n\n")

        orderDetails.append("MAKANAN:\n")
        var hasFoodOrder = false
        for (item in foodItems) {
            if (item.quantity > 0) {
                hasFoodOrder = true
                orderDetails.append("${item.name} x${item.quantity} = Rp ${item.price * item.quantity}\n")
            }
        }
        if (!hasFoodOrder) {
            orderDetails.append("Tidak ada pesanan\n")
        }

        orderDetails.append("\nMINUMAN:\n")
        var hasDrinkOrder = false
        for (item in drinkItems) {
            if (item.quantity > 0) {
                hasDrinkOrder = true
                orderDetails.append("${item.name} x${item.quantity} = Rp ${item.price * item.quantity}\n")
            }
        }
        if (!hasDrinkOrder) {
            orderDetails.append("Tidak ada pesanan\n")
        }

        orderDetails.append("\n====================\n")
        orderDetails.append("TOTAL: Rp ${calculateTotal()}")

        return orderDetails.toString()
    }

    // Fungsi untuk reset semua pesanan
    private fun resetOrder() {
        // Reset semua quantity
        for (item in foodItems) {
            item.quantity = 0
        }
        for (item in drinkItems) {
            item.quantity = 0
        }

        Toast.makeText(this, "Pesanan direset", Toast.LENGTH_SHORT).show()
    }

    // menampilkan toast dengan total
    fun showTotal() {
        val total = calculateTotal()
        if (total > 0) {
            Toast.makeText(this, "Total Pesanan: Rp $total", Toast.LENGTH_LONG).show()
        } else {
            Toast.makeText(this, "Belum ada pesanan", Toast.LENGTH_SHORT).show()
        }
    }

    // Fungsi untuk menampilkan detail pesanan
    fun showOrderDetails() {
        val details = getOrderDetails()
        Toast.makeText(this, details, Toast.LENGTH_LONG).show()
    }
}


