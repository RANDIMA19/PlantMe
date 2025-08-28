package com.example.madlabexam2

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.LinearLayout

class Delivery : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_delivery)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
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
                        // Already on delivery page, do nothing
                    }
                    R.id.nav_cart -> {
                        if (this::class.java.simpleName != "Cart") {
                            startActivity(Intent(this, Cart::class.java))
                        }
                    }
                }
            }
        }

        // Set delivery as default selected since we're on the delivery page
        findViewById<LinearLayout>(R.id.nav_delivery).isSelected = true
    }
}