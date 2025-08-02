package com.example.akuapotik

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class TransaksiActivity : AppCompatActivity() {
    private val daftarPembelian = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {


        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transaksi)

        val btnKembali = findViewById<Button>(R.id.btnKembali)
        btnKembali.setOnClickListener {
            finish() // Cukup panggil finish untuk kembali ke sebelumnya
        }

        val etNamaPembeli = findViewById<EditText>(R.id.etNamaPembeli)
        val etObat = findViewById<EditText>(R.id.etObat)
        val etJumlah = findViewById<EditText>(R.id.etJumlah)
        val btnSimpan = findViewById<Button>(R.id.btnSimpanTransaksi)
        val btnLihatPembelian = findViewById<Button>(R.id.btnLihatPembelian)

        btnSimpan.setOnClickListener {
            val pembeli = etNamaPembeli.text.toString()
            val obat = etObat.text.toString()
            val jumlah = etJumlah.text.toString()
            if (pembeli.isNotEmpty() && obat.isNotEmpty() && jumlah.isNotEmpty()) {
                daftarPembelian.add("Pembeli: $pembeli\nObat: $obat\nJumlah: $jumlah")
                Toast.makeText(this, "Data disimpan", Toast.LENGTH_SHORT).show()
                etNamaPembeli.text.clear()
                etObat.text.clear()
                etJumlah.text.clear()
            } else {
                Toast.makeText(this, "Lengkapi semua field", Toast.LENGTH_SHORT).show()
            }
        }

        btnLihatPembelian.setOnClickListener {
            val intent = Intent(this, DataPembeliActivity::class.java)
            intent.putStringArrayListExtra("dataPembelian", ArrayList(daftarPembelian))
            startActivity(intent)
        }
    }
}


