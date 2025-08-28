package com.example.madlabexam2

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Onboarding2 : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding2)

        val btnNext2 = findViewById<Button>(R.id.next2)
        btnNext2.setOnClickListener {
            val intent = Intent(this, Onboarding3::class.java)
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