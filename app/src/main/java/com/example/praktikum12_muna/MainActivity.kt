package com.example.praktikum12_muna

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvMessage = findViewById<TextView>(R.id.tvMessage)
        val btnToggle = findViewById<Button>(R.id.btnToggle)
        val btnOpen = findViewById<Button>(R.id.btnOpenLayoutPractice)

        var isHalo = true

        btnToggle.setOnClickListener {
            if (isHalo) {
                tvMessage.text = "Selamat Datang di Perkuliahan Mobile Programming"
                isHalo = false
            }   else {
                tvMessage.text = "Halo Muna Rahimatul Olya"
                isHalo = true
            }
        }

        btnOpen.setOnClickListener{
            val intent = Intent(this, LayoutPracticeActivity::class.java)
            startActivity(intent)
        }
    }
}
