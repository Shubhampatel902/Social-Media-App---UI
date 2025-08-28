package com.example.demoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class VerifyOtp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.verify_otp)

        val btnNext: Button = findViewById(R.id.btn_verify)
        btnNext.setOnClickListener {
            val intent = Intent(this, ScfVerify::class.java)
            startActivity(intent)
        }
    }
}
