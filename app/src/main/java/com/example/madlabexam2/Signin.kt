package com.example.madlabexam2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Signin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Find the Login button
        val loginButton = findViewById<Button>(R.id.login)
        loginButton.setOnClickListener {
            // Navigate to Home page (replace HomeActivity::class.java with your actual home activity)
            val intent = Intent(this, Home1::class.java)
            startActivity(intent)
        }

        // Find the Sign Up text view
        val signUpText = findViewById<TextView>(R.id.sign_up_page)
        signUpText.setOnClickListener {
            // Navigate to Signup page
            val intent = Intent(this, Signup::class.java)
            startActivity(intent)
        }
    }
}