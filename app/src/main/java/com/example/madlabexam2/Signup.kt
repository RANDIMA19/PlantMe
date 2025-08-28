package com.example.madlabexam2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Find the Sign Up button
        val signUpButton = findViewById<Button>(R.id.sign_up)
        signUpButton.setOnClickListener {
            // Navigate to OTP verification page
            val intent = Intent(this, OTPverification1::class.java)
            startActivity(intent)
        }

        // Find the Sign In text view
        val signInText = findViewById<TextView>(R.id.sign_in_page)
        signInText.setOnClickListener {
            // Navigate to SignIn page
            val intent = Intent(this, Signin::class.java)
            startActivity(intent)
        }
    }
}