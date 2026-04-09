package com.vania.dailyjournal

import android.content.Context
import java.text.SimpleDateFormat
import java.util.*

class JournalManager(private val context: Context) {

    /**
     * Menyimpan entri jurnal ke Internal Storage.
     * Nama file menggunakan format: journal_YYYY-MM-DD_HH-mm-ss.txt
     */
    fun saveEntry(title: String, content: String) {
        // Pembuatan timestamp untuk nama file yang unik
        val timestamp = SimpleDateFormat("yyyy-MM-dd_HH-mm-ss",
            Locale.getDefault()).format(Date())

        val filename = "journal_${timestamp}.txt"

        val fullContent = "$title\n${Date()}\n\n$content"

        context.openFileOutput(filename, Context.MODE_PRIVATE).use { output ->
            output.write(fullContent.toByteArray())
        }
    }

    /**
     * Mengambil semua nama file jurnal yang tersimpan.
     * Difilter berdasarkan prefix "journal_" dan diurutkan terbaru (descending).
     */
    fun getAllEntries(): List<String> {
        return context.fileList()
            .filter { it.startsWith("journal_") }
            .sortedDescending()
    }

    /**
     * Membaca isi teks dari sebuah file jurnal tertentu.
     */
    fun readEntry(filename: String): String {
        return context.openFileInput(filename)
            .bufferedReader()
            .use { it.readText() }
    }

    /**
     * Menghapus file jurnal (Opsional - Berguna untuk fitur delete).
     */
    fun deleteEntry(filename: String): Boolean {
        return context.deleteFile(filename)
    }
}