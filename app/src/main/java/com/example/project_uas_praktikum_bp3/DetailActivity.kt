package com.example.project_uas_praktikum_bp3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project_uas_praktikum_bp3.model.Makanan

class DetailActivity : AppCompatActivity() {

    private lateinit var imgMakanan: ImageView
    private lateinit var tvNama: TextView
    private lateinit var tvDeskripsi: TextView
    private lateinit var tvBahanUtama: TextView
    private lateinit var btnLihatResep: Button
    private lateinit var btnKembali: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initViews()
        loadData()
        setupListeners()
    }

    private fun initViews() {
        imgMakanan = findViewById(R.id.img_detail_makanan)
        tvNama = findViewById(R.id.tv_detail_nama)
        tvDeskripsi = findViewById(R.id.tv_detail_deskripsi)
        tvBahanUtama = findViewById(R.id.tv_bahan_utama)
        btnLihatResep = findViewById(R.id.btn_lihat_resep)
        btnKembali = findViewById(R.id.btn_kembali)
    }

    private fun loadData() {
        @Suppress("DEPRECATION")
        val makanan = intent.getParcelableExtra<Makanan>("makanan")

        makanan?.let {
            imgMakanan.setImageResource(it.gambar)
            tvNama.text = it.nama
            tvDeskripsi.text = it.deskripsiLengkap

            val bahanUtamaText = it.bahanUtama.joinToString("\n") { bahan -> "• $bahan" }
            tvBahanUtama.text = bahanUtamaText
        }
    }

    private fun setupListeners() {
        @Suppress("DEPRECATION")
        val makanan = intent.getParcelableExtra<Makanan>("makanan")

        btnLihatResep.setOnClickListener {
            val intent = Intent(this, ResepActivity::class.java)
            intent.putExtra("makanan", makanan)
            startActivity(intent)
        }

        btnKembali.setOnClickListener {
            finish()
        }
    }
}

