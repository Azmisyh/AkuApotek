
package com.example.akuapotik

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.akuapotik.R

class DataPembeliActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {




        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_data_pembeli)

        val btnKembali = findViewById<Button>(R.id.btnKembali)
        btnKembali.setOnClickListener {
            finish() // Cukup panggil finish untuk kembali ke sebelumnya
        }

        val tvDataPembelian = findViewById<TextView>(R.id.tvDataPembelian)
        val dataList = intent.getStringArrayListExtra("dataPembelian")

        tvDataPembelian.text = if (dataList.isNullOrEmpty()) {
            "Belum ada transaksi."
        } else {
            dataList.joinToString("\n\n")
        }
    }
}



