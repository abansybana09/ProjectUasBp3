package com.example.project_uas_praktikum_bp3

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AboutActivity : AppCompatActivity() {

    private lateinit var imgProfile: ImageView
    private lateinit var tvNama: TextView
    private lateinit var tvNim: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvDeskripsi: TextView
    private lateinit var btnKembali: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about)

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
        imgProfile = findViewById(R.id.img_profile)
        tvNama = findViewById(R.id.tv_nama_developer)
        tvNim = findViewById(R.id.tv_nim)
        tvEmail = findViewById(R.id.tv_email)
        tvDeskripsi = findViewById(R.id.tv_deskripsi_app)
        btnKembali = findViewById(R.id.btn_kembali_about)
    }

    private fun loadData() {
        // Data developer - silakan ganti sesuai dengan data Anda
        imgProfile.setImageResource(R.drawable.about)
        tvNama.text = "Mohamad Aban Sy'bana"
        tvNim.text = "NIM: 20230810012"
        tvEmail.text = "muhamadaban81@email.com"
        tvDeskripsi.text = "Aplikasi Wisata Kuliner Kuningan adalah aplikasi yang menampilkan berbagai makanan khas daerah Kuningan, Jawa Barat. Aplikasi ini dibuat sebagai tugas UAS Praktikum BP3. Aplikasi ini menyediakan informasi lengkap tentang makanan tradisional Kuningan beserta resep dan cara membuatnya."
    }

    private fun setupListeners() {
        btnKembali.setOnClickListener {
            finish()
        }
    }
}

