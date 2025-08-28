package com.example.madlabexam2

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.LinearLayout
import android.widget.Button
import androidx.cardview.widget.CardView
import android.widget.ImageView // Import ImageView

class Home1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home1)

        // Set up window insets for edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Set up bottom navigation
        setupBottomNavigation()

        // Set up button click listeners
        setupButtonClickListeners()

        // Set up plant card click listeners
        setupPlantCardClickListeners()

        // Set up profile icon click listener
        setupProfileIconClickListener()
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
                when (item.id) {
                    R.id.nav_home -> {
                        // Do nothing, already on Home1
                    }
                    R.id.nav_search -> {
                        startActivity(Intent(this, Searchpage::class.java))
                        finish()
                    }
                    R.id.nav_orders -> {
                        startActivity(Intent(this, Orderhistory::class.java))
                        finish()
                    }
                    R.id.nav_delivery -> {
                        startActivity(Intent(this, Delivery::class.java))
                        finish()
                    }
                    R.id.nav_cart -> {
                        startActivity(Intent(this, Cart::class.java))
                        finish()
                    }
                }

                // Update selection state (if you want to highlight selected tab later)
                navItems.forEach { it.isSelected = false }
                item.isSelected = true
            }
        }

        // Set home as default selected
        findViewById<LinearLayout>(R.id.nav_home).isSelected = true
    }

    private fun setupButtonClickListeners() {
        // Outdoor button - redirect to Home2
        val outdoorButton = findViewById<Button>(R.id.button8)
        outdoorButton.setOnClickListener {
            val intent = Intent(this, Home2::class.java)
            startActivity(intent)
        }

        // Medicinal button - redirect to Home3
        val medicinalButton = findViewById<Button>(R.id.button9)
        medicinalButton.setOnClickListener {
            val intent = Intent(this, Home3::class.java)
            startActivity(intent)
        }
    }

    private fun setupPlantCardClickListeners() {
        // Plant2 card - redirect to Cart
        val plant2Card = findViewById<CardView>(R.id.plant2_card)
        plant2Card.setOnClickListener {
            val intent = Intent(this, Cart::class.java)
            startActivity(intent)
        }
    }

    private fun setupProfileIconClickListener() {
        // Profile icon - redirect to Profile page
        val profileIcon = findViewById<ImageView>(R.id.profileIcon)
        profileIcon.setOnClickListener {
            val intent = Intent(this, Profile::class.java)
            startActivity(intent)
        }
    }
}