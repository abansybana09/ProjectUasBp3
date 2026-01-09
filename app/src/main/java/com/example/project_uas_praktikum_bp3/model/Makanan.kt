package com.example.project_uas_praktikum_bp3.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Makanan(
    val id: Int,
    val nama: String,
    val deskripsiSingkat: String,
    val deskripsiLengkap: String,
    val bahanUtama: List<String>,
    val bahanResep: List<String>,
    val langkahMasak: List<String>,
    val gambar: Int
) : Parcelable

