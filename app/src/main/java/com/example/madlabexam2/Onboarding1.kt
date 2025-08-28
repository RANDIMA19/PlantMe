package com.example.madlabexam2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Onboarding1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding1)

        val btnNext1 = findViewById<Button>(R.id.next1)
        btnNext1.setOnClickListener {
            val intent = Intent(this, Onboarding2::class.java)
            startActivity(intent)
        }

        val skipButton = findViewById<TextView>(R.id.textView43)
        skipButton.setOnClickListener {
            val intent = Intent(this, Signin::class.java)
            startActivity(intent)
            finish() // Optional: finish current activity so user can't go back
        }
    }
}