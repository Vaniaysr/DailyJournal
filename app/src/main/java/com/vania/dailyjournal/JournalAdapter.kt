package com.vania.dailyjournal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class JournalAdapter(
    private val fileList: List<String>,
    private val onItemClick: (String) -> Unit,
    private val onDeleteClick: (String) -> Unit // 1. Tambahkan callback hapus di sini
) : RecyclerView.Adapter<JournalAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvFileName: TextView = view.findViewById(R.id.tvFileName)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDelete) // 2. Tambahkan inisialisasi tombol hapus
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_journal, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val fileName = fileList[position]
        val manager = JournalManager(holder.itemView.context)

        try {
            val content = manager.readEntry(fileName)
            val title = content.lines().firstOrNull() ?: "Tanpa Judul"
            holder.tvFileName.text = title
        } catch (e: Exception) {
            holder.tvFileName.text = fileName
        }

        holder.itemView.setOnClickListener { onItemClick(fileName) }

        holder.btnDelete.setOnClickListener { onDeleteClick(fileName) }
    }

    override fun getItemCount(): Int = fileList.size
}