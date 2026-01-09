package com.example.project_uas_praktikum_bp3

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.CheckBox
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project_uas_praktikum_bp3.model.Makanan

class ResepActivity : AppCompatActivity() {

    private lateinit var imgMakanan: ImageView
    private lateinit var tvNama: TextView
    private lateinit var containerBahan: LinearLayout
    private lateinit var tvLangkah: TextView
    private lateinit var btnKembali: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resep)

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
        imgMakanan = findViewById(R.id.img_resep_makanan)
        tvNama = findViewById(R.id.tv_resep_nama)
        containerBahan = findViewById(R.id.container_bahan)
        tvLangkah = findViewById(R.id.tv_langkah)
        btnKembali = findViewById(R.id.btn_kembali_resep)
    }

    private fun loadData() {
        @Suppress("DEPRECATION")
        val makanan = intent.getParcelableExtra<Makanan>("makanan")

        makanan?.let {
            imgMakanan.setImageResource(it.gambar)
            tvNama.text = "Resep ${it.nama}"

            // Add checkboxes for ingredients
            containerBahan.removeAllViews()
            it.bahanResep.forEach { bahan ->
                val checkBox = CheckBox(this).apply {
                    text = bahan
                    textSize = 14f
                    setPadding(8, 8, 8, 8)
                }
                containerBahan.addView(checkBox)
            }

            // Add numbered steps
            val langkahText = it.langkahMasak.mapIndexed { index, langkah ->
                "${index + 1}. $langkah"
            }.joinToString("\n\n")
            tvLangkah.text = langkahText
        }
    }

    private fun setupListeners() {
        btnKembali.setOnClickListener {
            finish()
        }
    }
}

