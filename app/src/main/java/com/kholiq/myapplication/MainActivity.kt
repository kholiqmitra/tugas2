package com.kholiq.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi komponen View
        val etJamSewa = findViewById<EditText>(R.id.etJamSewa)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        // Menentukan tarif per jam
        val tarifPerJam = 5000

        // Mengimplementasikan aksi onClick
        btnHitung.setOnClickListener {
            val inputJam = etJamSewa.text.toString()

            // Validasi input agar aplikasi tidak crash jika kosong
            if (inputJam.isNotEmpty()) {
                val jam = inputJam.toInt()
                val totalBiaya = jam * tarifPerJam

                // Menampilkan output
                tvHasil.text = "Total: Rp $totalBiaya"
            } else {
                Toast.makeText(this, "Mohon masukkan jam sewa!", Toast.LENGTH_SHORT).show()
                tvHasil.text = "Total: Rp 0"
            }
        }
    }
}