package com.example.demoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ProfileType : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_type)

        val btnNext: Button = findViewById(R.id.btn_continue)
        btnNext.setOnClickListener {
            val intent = Intent(this, ProfileSetup::class.java)
            startActivity(intent)
        }
    }
}
