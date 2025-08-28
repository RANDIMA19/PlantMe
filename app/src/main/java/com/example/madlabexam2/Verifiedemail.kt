package com.example.madlabexam2

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Verifiedemail : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_verifiedemail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Create a handler to delay navigation by 3 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            // Navigate to Home1 page after 3 seconds
            val intent = Intent(this, Home1::class.java)
            startActivity(intent)
            finish() // Close this activity so user can't go back
        }, 3000) // 3000 milliseconds = 3 seconds
    }
}