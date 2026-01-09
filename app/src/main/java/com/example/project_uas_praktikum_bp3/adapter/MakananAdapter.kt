package com.example.project_uas_praktikum_bp3.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.project_uas_praktikum_bp3.R
import com.example.project_uas_praktikum_bp3.model.Makanan

class MakananAdapter(
    private val listMakanan: List<Makanan>,
    private val onItemClick: (Makanan) -> Unit
) : RecyclerView.Adapter<MakananAdapter.MakananViewHolder>() {

    inner class MakananViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgMakanan: ImageView = itemView.findViewById(R.id.img_makanan)
        val tvNama: TextView = itemView.findViewById(R.id.tv_nama_makanan)
        val tvDeskripsi: TextView = itemView.findViewById(R.id.tv_deskripsi_singkat)

        fun bind(makanan: Makanan) {
            imgMakanan.setImageResource(makanan.gambar)
            tvNama.text = makanan.nama
            tvDeskripsi.text = makanan.deskripsiSingkat

            itemView.setOnClickListener {
                onItemClick(makanan)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MakananViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_makanan, parent, false)
        return MakananViewHolder(view)
    }

    override fun onBindViewHolder(holder: MakananViewHolder, position: Int) {
        holder.bind(listMakanan[position])
    }

    override fun getItemCount(): Int = listMakanan.size
}

