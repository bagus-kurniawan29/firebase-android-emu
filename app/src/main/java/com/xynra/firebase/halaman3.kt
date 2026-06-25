package com.xynra.firebase
import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity

class halaman3 : ComponentActivity() {

    private lateinit var db: DatabaseHelper

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_halaman3)

        db = DatabaseHelper(this)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNim = findViewById<EditText>(R.id.etNim)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val btnTampil = findViewById<Button>(R.id.btnTampil)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString()
            val nim = etNim.text.toString()

            val sukses = db.insertData(nama, nim)

            if (sukses) {
                Toast.makeText(this, "Data Berhasil Disimpan", Toast.LENGTH_SHORT).show()
                etNama.text.clear()
                etNim.text.clear()
            } else {
                Toast.makeText(this, "Gagal Menyimpan", Toast.LENGTH_SHORT).show()
            }
        }

        btnTampil.setOnClickListener {
            tvHasil.text = db.tampilData()
        }
    }
}