package com.example.madlabexam2

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import android.view.animation.AnimationUtils
import android.widget.ProgressBar

class MainActivity : AppCompatActivity() {

    private val splashTimeOut: Long = 4000 // 3 seconds

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val progressBar = findViewById<ProgressBar>(R.id.progressBar12)

        // Add animation to the progress bar
        val fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
        fadeIn.duration = 2000
        progressBar.startAnimation(fadeIn)

        // Optionally create a progress animation
        animateProgress(progressBar)

        // Navigate to Onboarding1 after delay
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, Onboarding1::class.java)
            startActivity(intent)
            finish() // close splash so user can't go back
        }, splashTimeOut)
    }

    private fun animateProgress(progressBar: ProgressBar) {
        // This creates a smooth progress animation
        android.animation.ValueAnimator.ofInt(0, 100).apply {
            duration = splashTimeOut - 500 // Slightly shorter than splash time
            addUpdateListener {
                progressBar.progress = it.animatedValue as Int
            }
            start()
        }
    }
}