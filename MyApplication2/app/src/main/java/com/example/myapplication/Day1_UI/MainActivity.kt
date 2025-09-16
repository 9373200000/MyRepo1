package com.example.myapplication.Day1_UI

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnLight = findViewById<Button>(R.id.btn_light)
        val btnDark = findViewById<Button>(R.id.btn_dark)
        val layout = findViewById<LinearLayout>(R.id.main)

        btnLight.setOnClickListener {
            //Change the app theame to LIGHT mode
            layout.setBackgroundResource(R.color.purple_200)
        }
        btnDark.setOnClickListener {
            layout.setBackgroundResource(R.color.black)
        }
    }
}