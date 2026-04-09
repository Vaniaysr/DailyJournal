package com.vania.dailyjournal

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var journalManager: JournalManager
    private lateinit var rvJournal: RecyclerView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var tvWelcome: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // --- 1. LOGIKA PENGECEKAN SETUP (TARUH DI SINI) ---
        val prefManager = PreferenceManager(this)
        if (!prefManager.isSetupDone) {
            val intent = Intent(this, SetupActivity::class.java)
            startActivity(intent)
            finish() // Menutup MainActivity agar tidak bisa di-back ke sini
            return // Menghentikan baris kode di bawah agar tidak dieksekusi
        }
        // --------------------------------------------------

        // 2. Jika sudah setup, baru jalankan UI seperti biasa
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Setup padding sistem agar tidak menabrak status bar
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inisialisasi View Header
        tvWelcome = findViewById(R.id.tvWelcome)
        tvWelcome.text = "Selamat datang kembali, ${prefManager.userName}!"

        // Inisialisasi Manager dan View lainnya
        journalManager = JournalManager(this)
        rvJournal = findViewById(R.id.rvJournal)
        fabAdd = findViewById(R.id.fabAdd)

        rvJournal.layoutManager = LinearLayoutManager(this)

        fabAdd.setOnClickListener {
            startActivity(Intent(this, WriteActivity::class.java))
        }

        updateList()
    }

    override fun onResume() {
        super.onResume()
        updateList()

        // Update nama sapaan jika user baru saja menggantinya di Settings
        val prefManager = PreferenceManager(this)
        tvWelcome.text = "Selamat datang kembali, ${prefManager.userName}!"
    }

    private fun updateList() {
        val files = journalManager.getAllEntries()

        val adapter = JournalAdapter(
            files,
            onItemClick = { fileName ->
                val intent = Intent(this, ReadActivity::class.java)
                intent.putExtra("FILE_NAME", fileName)
                startActivity(intent)
            },
            onDeleteClick = { fileName ->
                val success = journalManager.deleteEntry(fileName)
                if (success) {
                    Toast.makeText(this, "Jurnal dihapus", Toast.LENGTH_SHORT).show()
                    updateList()
                } else {
                    Toast.makeText(this, "Gagal menghapus jurnal", Toast.LENGTH_SHORT).show()
                }
            }
        )
        rvJournal.adapter = adapter
    }
}