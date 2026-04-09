package com.vania.dailyjournal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_settings)

        // Handling padding sistem (Edge-to-Edge)
        val mainView = findViewById<android.view.View>(R.id.main)
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }

        val prefManager = PreferenceManager(this)

        val etUpdateName = findViewById<EditText>(R.id.etUpdateName)
        val btnSaveName = findViewById<Button>(R.id.btnSaveName)
        val switchDark = findViewById<Switch>(R.id.switchDarkMode)

        etUpdateName.setText(prefManager.userName)
        switchDark.isChecked = prefManager.isDarkMode

        btnSaveName.setOnClickListener {
            val newName = etUpdateName.text.toString().trim()
            if (newName.isNotEmpty()) {
                prefManager.userName = newName
                Toast.makeText(this, "Nama diperbarui!", Toast.LENGTH_SHORT).show()
            }
        }

        switchDark.setOnCheckedChangeListener { _, isChecked ->
            prefManager.isDarkMode = isChecked

            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
    }
}