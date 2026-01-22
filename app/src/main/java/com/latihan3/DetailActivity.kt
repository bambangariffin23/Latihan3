package com.latihan3

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.latihan3.R

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvNim = findViewById<TextView>(R.id.tvNim)
        val tvProdi = findViewById<TextView>(R.id.tvProdi)

        // Membaca data dari Intent
        tvNama.text = "Nama : " + intent.getStringExtra("NAMA")
        tvNim.text = "NIM : " + intent.getStringExtra("NIM")
        tvProdi.text = "Prodi : " + intent.getStringExtra("PRODI")
    }
}