package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.Button
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*;

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnDownload = findViewById<Button>(R.id.btn_download)
        val btnAttach = findViewById<Button>(R.id.btn_attach)

        btnDownload.setOnClickListener {
            Toast.makeText(applicationContext,"DOWNLODING...", Toast.LENGTH_LONG).show()
        }

        btnAttach.setOnClickListener {
            Toast.makeText(applicationContext,"ATTACH...",Toast.LENGTH_SHORT).show()
        }
    }
}