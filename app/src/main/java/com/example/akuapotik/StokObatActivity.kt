package com.example.akuapotik

import android.app.AlertDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class StokObatActivity : AppCompatActivity() {

    private val daftarObat = mutableListOf<Obat>()
    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>

    data class Obat(var nama: String, var jumlah: Int)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_stok_obat)

        val btnKembali = findViewById<Button>(R.id.btnKembali)
        btnKembali.setOnClickListener {
            finish() // Cukup panggil finish untuk kembali ke sebelumnya
        }

        val etNamaObat = findViewById<EditText>(R.id.etNamaObat)
        val etJumlahStok = findViewById<EditText>(R.id.etJumlahStok)
        val btnTambahObat = findViewById<Button>(R.id.btnTambahObat)
        listView = findViewById(R.id.listViewObat)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, getObatList())
        listView.adapter = adapter

        btnTambahObat.setOnClickListener {
            val nama = etNamaObat.text.toString().trim()
            val jumlahStr = etJumlahStok.text.toString().trim()

            if (nama.isNotEmpty() && jumlahStr.isNotEmpty()) {
                val jumlah = jumlahStr.toIntOrNull()
                if (jumlah == null || jumlah < 0) {
                    Toast.makeText(this, "Jumlah harus angka positif", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val existing = daftarObat.find { it.nama.equals(nama, ignoreCase = true) }
                if (existing != null) {
                    existing.jumlah += jumlah
                } else {
                    daftarObat.add(Obat(nama, jumlah))
                }

                refreshList()
                etNamaObat.text.clear()
                etJumlahStok.text.clear()
            } else {
                Toast.makeText(this, "Isi semua kolom", Toast.LENGTH_SHORT).show()
            }
        }

        listView.setOnItemClickListener { _, _, position, _ ->
            val obat = daftarObat[position]
            showEditDialog(obat, position)
        }
    }

    private fun getObatList(): List<String> {
        return daftarObat.map { "${it.nama} - ${it.jumlah} unit" }
    }

    private fun refreshList() {
        adapter.clear()
        adapter.addAll(getObatList())
        adapter.notifyDataSetChanged()
    }

    private fun showEditDialog(obat: Obat, position: Int) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_edit_obat, null)
        val etEditJumlah = dialogView.findViewById<EditText>(R.id.etEditJumlah)

        etEditJumlah.setText(obat.jumlah.toString())

        AlertDialog.Builder(this)
            .setTitle("Edit/Hapus Obat")
            .setView(dialogView)
            .setPositiveButton("Simpan") { _, _ ->
                val newJumlah = etEditJumlah.text.toString().toIntOrNull()
                if (newJumlah != null && newJumlah >= 0) {
                    obat.jumlah = newJumlah
                    refreshList()
                } else {
                    Toast.makeText(this, "Jumlah tidak valid", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Hapus") { _, _ ->
                daftarObat.removeAt(position)
                refreshList()
            }
            .setNeutralButton("Batal", null)
            .show()
    }
}
