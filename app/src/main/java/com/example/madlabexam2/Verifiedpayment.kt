package com.example.madlabexam2

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Verifiedpayment : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_verifiedpayment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Use Handler to delay navigation by 3 seconds (3000 milliseconds)
        Handler(Looper.getMainLooper()).postDelayed({
            // Create an intent to navigate to Home1 activity
            val intent = Intent(this, Home1::class.java)
            startActivity(intent)

            // Finish current activity so user can't go back to verification screen
            finish()
        }, 3000) // 3000 milliseconds = 3 seconds
    }
}