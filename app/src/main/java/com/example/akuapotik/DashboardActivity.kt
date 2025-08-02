package com.example.akuapotik

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)


        findViewById<Button>(R.id.btnPembeli).setOnClickListener {
            startActivity(Intent(this, DataPembeliActivity::class.java))
        }

        findViewById<Button>(R.id.btnStokObat).setOnClickListener {
            startActivity(Intent(this, StokObatActivity::class.java))
        }

        findViewById<Button>(R.id.btnTransaksi).setOnClickListener {
            startActivity(Intent(this, TransaksiActivity::class.java))
        }
    }
}

