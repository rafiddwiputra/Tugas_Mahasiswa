package com.example.daftar_tugas_m

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import dev.rafid.daftar_tugas_m.Mahasiswa
import dev.rafid.daftar_tugas_m.R
import dev.rafid.daftar_tugas_m.StatusPengumpulan

class MahasiswaAdapter(val ListMahasiswa: List<Mahasiswa>,
    val onClickItem:(Mahasiswa) -> Unit ):
    RecyclerView.Adapter<MahasiswaAdapter.MahasiswaViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MahasiswaViewHolder {
        val layout = LayoutInflater.from(parent.context).inflate(
            R.layout.item_mahasiswa,
            parent,
            false
        )
        return MahasiswaViewHolder(layout)
    }
    override fun onBindViewHolder(
        holder: MahasiswaViewHolder,
        position: Int
    ) {
        val mahasiswa = ListMahasiswa[position]

        holder.textViewName

        holder.textViewName.text = mahasiswa.fullName
        holder.textViewNIM.text = mahasiswa.nim

        if (mahasiswa.statusPengumpulan == StatusPengumpulan.SUDAH_DINILAI) {
            holder.textViewStatus.text = mahasiswa.nilai.toString()
        }else{
            holder.textViewStatus.text = mahasiswa.statusPengumpulan.toString()
        }
    }
    override fun getItemCount(): Int {
        return ListMahasiswa.size
    }
    //extend recylerview.viewholder
    class MahasiswaViewHolder(val row: View): RecyclerView.ViewHolder(row){
        val textViewName = row.findViewById<TextView>(R.id.textViewNama)
        val textViewNIM = row.findViewById<TextView>(R.id.textViewNIM)
        val textViewStatus = row.findViewById<TextView>(R.id.textViewStatus)
    }
}