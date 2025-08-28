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

class Cart : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cart)

        // Set up window insets for edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Find the Buy Now button and set click listener
        val buyNowButton = findViewById<Button>(R.id.button)
        buyNowButton.setOnClickListener {
            // Create an intent to navigate to Placeorder1 activity
            val intent = Intent(this, Placeorder1::class.java)
            startActivity(intent)
        }

        // Optional: Add back arrow functionality if needed
        val backArrow = findViewById<ImageView>(R.id.backArrow)
        backArrow.setOnClickListener {
            // Go back to previous activity
            finish()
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
                when (item.id) {
                    R.id.nav_home -> {
                        startActivity(Intent(this, Home1::class.java))
                        finish()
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
                        // Already on cart
                    }
                }

                // Update selection state
                navItems.forEach { it.isSelected = false }
                item.isSelected = true
            }
        }

        // Set Cart as selected by default
        findViewById<LinearLayout>(R.id.nav_cart).isSelected = true
    }
}
