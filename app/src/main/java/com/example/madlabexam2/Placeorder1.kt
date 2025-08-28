package com.example.madlabexam2

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

class Placeorder1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_placeorder1)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Find the profile icon and set click listener
        val profileIcon = findViewById<ImageView>(R.id.profileIcon)
        profileIcon.setOnClickListener {
            // Navigate to Profile page
            val intent = Intent(this, Profile::class.java)
            startActivity(intent)
        }

        // Find the Place Order button and set click listener
        val placeOrderButton = findViewById<Button>(R.id.button4)
        placeOrderButton.setOnClickListener {
            // Navigate to Addcarddetails page
            val intent = Intent(this, Addcarddetails::class.java)
            startActivity(intent)
        }

        // Find the Pick Up text and set click listener
        val pickUpText = findViewById<TextView>(R.id.textView42)
        pickUpText.setOnClickListener {
            // Navigate to Placeorder2 page
            val intent = Intent(this, Placeorder2::class.java)
            startActivity(intent)
        }

        // Set up bottom navigation
        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        val navItems = listOf(
            findViewById<LinearLayout>(R.id.nav_home),
            findViewById<LinearLayout>(R.id.nav_search),
            findViewById<LinearLayout>(R.id.nav_orders),
            findViewById<LinearLayout>(R.id.nav_delivery),
            findViewById<LinearLayout>(R.id.nav_cart)
        )

        navItems.forEach { item ->
            item.setOnClickListener {
                navItems.forEach { it.isSelected = false }
                item.isSelected = true

                when (item.id) {
                    R.id.nav_home -> {
                        if (this::class.java.simpleName != "Home1") {
                            startActivity(Intent(this, Home1::class.java))
                        }
                    }
                    R.id.nav_search -> {
                        if (this::class.java.simpleName != "Searchpage") {
                            startActivity(Intent(this, Searchpage::class.java))
                        }
                    }
                    R.id.nav_orders -> {
                        if (this::class.java.simpleName != "Orderhistory") {
                            startActivity(Intent(this, Orderhistory::class.java))
                        }
                    }
                    R.id.nav_delivery -> {
                        if (this::class.java.simpleName != "Delivery") {
                            startActivity(Intent(this, Delivery::class.java))
                        }
                    }
                    R.id.nav_cart -> {
                        if (this::class.java.simpleName != "Cart") {
                            startActivity(Intent(this, Cart::class.java))
                        }
                    }
                }
            }
        }

        // Since this is a checkout/order page, select cart since it's related to the ordering process
        findViewById<LinearLayout>(R.id.nav_cart).isSelected = true
    }
}