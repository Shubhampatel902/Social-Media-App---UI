package com.example.demoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.signup)

        val btnNext: Button = findViewById(R.id.otp)
        btnNext.setOnClickListener {
            val intent = Intent(this, VerifyOtp::class.java)
            startActivity(intent)
        }
    }
}
